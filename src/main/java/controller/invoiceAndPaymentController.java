package controller;

import DTO.InvoiceDTO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import scene.SceneManager;
import service.InvoiceService;
import service.impl.InvoiceServiceImpl;
import util.AlertUtil;

import java.util.List;
import java.util.Objects;

public class invoiceAndPaymentController {

    // Form Controls
    @FXML public TextField txtInvoiceId;
    @FXML public ComboBox<String> cmbRepairId;
    @FXML public TextField txtCustomerDevice;
    @FXML public ComboBox<String> cmbPaymentMethod;
    @FXML public TextField txtPartsTotal;
    @FXML public TextField txtServiceFee;
    @FXML public TextField txtDiscount;
    @FXML public TextField txtNetTotal;
    @FXML public TextField txtPaidAmount;
    @FXML public TextField txtBalanceAmount;
    @FXML public ComboBox<String> cmbPaymentStatus;
    @FXML public TextArea txtNotes;

    // Action Buttons
    @FXML public Button btnSaveInvoice;
    @FXML public Button btnUpdatePayment;
    @FXML public Button btnDeleteInvoice;
    @FXML public Button btnClearForm;
    @FXML public Button btnResetFilter;

    // Filter & Table Controls
    @FXML public ComboBox<String> cmbFilterStatus;
    @FXML public TextField txtSearch;
    @FXML public TableView<InvoiceDTO> tblInvoices;
    @FXML public TableColumn<InvoiceDTO, String> colInvoiceId;
    @FXML public TableColumn<InvoiceDTO, String> colRepairId;
    @FXML public TableColumn<InvoiceDTO, String> colCustomerDevice;
    @FXML public TableColumn<InvoiceDTO, Double> colNetTotal;
    @FXML public TableColumn<InvoiceDTO, Double> colPaidAmount;
    @FXML public TableColumn<InvoiceDTO, Double> colBalanceAmount;
    @FXML public TableColumn<InvoiceDTO, String> colPaymentMethod;
    @FXML public TableColumn<InvoiceDTO, String> colPaymentStatus;

    private final InvoiceService invoiceService = new InvoiceServiceImpl();
    private final ObservableList<InvoiceDTO> masterInvoicesList = FXCollections.observableArrayList();
    private FilteredList<InvoiceDTO> filteredInvoices;

    @FXML
    public void initialize() {
        setupComboBoxes();
        setupTableColumns();
        loadInvoices();
        resetCalculatedFields();
    }

    private void setupComboBoxes() {
        // Repair IDs (ManageRepairService / Repository හරහා DB එකෙන් load කරන්න)
        ObservableList<String> repairIds = FXCollections.observableArrayList(
                "REP-0001",
                "REP-0002",
                "REP-0003"
        );
        cmbRepairId.setItems(repairIds);

        ObservableList<String> paymentMethods = FXCollections.observableArrayList(
                "Cash",
                "Card (Visa / Master)",
                "Bank Transfer",
                "QR / LankaPay"
        );
        cmbPaymentMethod.setItems(paymentMethods);

        ObservableList<String> paymentStatuses = FXCollections.observableArrayList(
                "Paid",
                "Partially Paid",
                "Pending"
        );
        cmbPaymentStatus.setItems(paymentStatuses);
        cmbPaymentStatus.setValue("Pending");

        ObservableList<String> filterStatuses = FXCollections.observableArrayList("All Statuses");
        filterStatuses.addAll(paymentStatuses);
        cmbFilterStatus.setItems(filterStatuses);
        cmbFilterStatus.setValue("All Statuses");
    }

    private void setupTableColumns() {
        colInvoiceId.setCellValueFactory(new PropertyValueFactory<>("invoiceId"));
        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomerDevice.setCellValueFactory(new PropertyValueFactory<>("customerDevice"));
        colNetTotal.setCellValueFactory(new PropertyValueFactory<>("netTotal"));
        colPaidAmount.setCellValueFactory(new PropertyValueFactory<>("paidAmount"));
        colBalanceAmount.setCellValueFactory(new PropertyValueFactory<>("balanceAmount"));
        colPaymentMethod.setCellValueFactory(new PropertyValueFactory<>("paymentMethod"));
        colPaymentStatus.setCellValueFactory(new PropertyValueFactory<>("paymentStatus"));
    }

    private void loadInvoices() {
        List<InvoiceDTO> invoices = invoiceService.getAllInvoices();
        masterInvoicesList.setAll(invoices != null ? invoices : FXCollections.emptyObservableList());

        filteredInvoices = new FilteredList<>(masterInvoicesList, invoice -> true);
        tblInvoices.setItems(filteredInvoices);
        applyFilters();
    }

    private void resetCalculatedFields() {
        txtPartsTotal.setText("0.00");
        txtServiceFee.setText("0.00");
        txtDiscount.setText("0.00");
        txtNetTotal.setText("0.00");
        txtPaidAmount.setText("0.00");
        txtBalanceAmount.setText("0.00");
    }

    // ==================== Selection & Calculation Handlers ====================

    public void handleRepairSelect(ActionEvent actionEvent) {
        String selectedRepairId = cmbRepairId.getValue();
        if (selectedRepairId == null || selectedRepairId.isBlank()) {
            txtCustomerDevice.clear();
            txtPartsTotal.setText("0.00");
            recalculateTotals();
            return;
        }

        // Repair DTO එකෙන් customer + device details load කරන්න (අවශ්‍ය නම් repairService එකෙන් ගන්න)
        txtCustomerDevice.setText(selectedRepairId + " - Customer & Device");

        // PartAllocation table එකෙන් අදාළ repairId එකට allocate කරපු parts වල lineTotal එකතුව ගන්නවා
        double partsSum = invoiceService.getAllocatedPartsTotalByRepairId(selectedRepairId);
        txtPartsTotal.setText(String.format("%.2f", partsSum));

        recalculateTotals();
    }

    public void handleAmountChange(KeyEvent keyEvent) {
        recalculateTotals();
    }

    private void recalculateTotals() {
        double partsTotal = parseDoubleOrZero(txtPartsTotal.getText());
        double serviceFee = parseDoubleOrZero(txtServiceFee.getText());
        double discount = parseDoubleOrZero(txtDiscount.getText());
        double paidAmount = parseDoubleOrZero(txtPaidAmount.getText());

        double netTotal = Math.max(0.0, (partsTotal + serviceFee) - discount);
        double balance = netTotal - paidAmount;

        txtNetTotal.setText(String.format("%.2f", netTotal));
        txtBalanceAmount.setText(String.format("%.2f", balance));

        if (netTotal > 0 && paidAmount >= netTotal) {
            cmbPaymentStatus.setValue("Paid");
        } else if (paidAmount > 0) {
            cmbPaymentStatus.setValue("Partially Paid");
        } else {
            cmbPaymentStatus.setValue("Pending");
        }
    }

    private double parseDoubleOrZero(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0.0;
        }
        try {
            return Math.max(0.0, Double.parseDouble(text.trim()));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private InvoiceDTO buildInvoiceDTOFromForm() {
        String invoiceId = txtInvoiceId.getText() == null ? "" : txtInvoiceId.getText().trim();
        String repairId = cmbRepairId.getValue();
        String customerDevice = txtCustomerDevice.getText() == null ? "" : txtCustomerDevice.getText().trim();
        double partsTotal = parseDoubleOrZero(txtPartsTotal.getText());
        double serviceFee = parseDoubleOrZero(txtServiceFee.getText());
        double discount = parseDoubleOrZero(txtDiscount.getText());
        double netTotal = Math.max(0.0, (partsTotal + serviceFee) - discount);
        double paidAmount = parseDoubleOrZero(txtPaidAmount.getText());
        double balanceAmount = netTotal - paidAmount;
        String paymentMethod = cmbPaymentMethod.getValue();
        String paymentStatus = cmbPaymentStatus.getValue();
        String notes = txtNotes.getText();

        return new InvoiceDTO(
                invoiceId,
                repairId,
                customerDevice,
                partsTotal,
                serviceFee,
                discount,
                netTotal,
                paidAmount,
                balanceAmount,
                paymentMethod,
                paymentStatus,
                notes
        );
    }

    // ==================== CRUD & Form Handlers ====================

    public void handleSaveInvoice(ActionEvent actionEvent) {
        String invoiceId = txtInvoiceId.getText() == null ? "" : txtInvoiceId.getText().trim();
        String repairId = cmbRepairId.getValue();
        String paymentMethod = cmbPaymentMethod.getValue();

        if (invoiceId.isEmpty() || repairId == null || repairId.isBlank() || paymentMethod == null) {
            AlertUtil.showWarning("Validation", "Please fill Invoice ID, Repair ID, and Payment Method.");
            return;
        }

        if (invoiceService.findInvoiceById(invoiceId) != null) {
            AlertUtil.showWarning("Duplicate ID", "Invoice ID " + invoiceId + " already exists.");
            return;
        }

        recalculateTotals();
        InvoiceDTO dto = buildInvoiceDTOFromForm();

        if (invoiceService.saveInvoice(dto)) {
            loadInvoices();
            AlertUtil.showInfo("Saved", "Invoice " + invoiceId + " saved successfully.");
            handleClearForm(null);
        } else {
            AlertUtil.showError("Error", "Failed to save invoice. Please check your inputs or database connection.");
        }
    }

    public void handleUpdatePayment(ActionEvent actionEvent) {
        String invoiceId = txtInvoiceId.getText() == null ? "" : txtInvoiceId.getText().trim();
        if (invoiceId.isEmpty()) {
            AlertUtil.showWarning("No Selection", "Please select an invoice row from the table to update payment.");
            return;
        }

        recalculateTotals();
        InvoiceDTO dto = buildInvoiceDTOFromForm();

        if (invoiceService.updatePayment(dto)) {
            loadInvoices();
            AlertUtil.showInfo("Updated", "Payment updated for invoice " + invoiceId + ".");
        } else {
            AlertUtil.showError("Error", "Failed to update payment for invoice " + invoiceId + ".");
        }
    }

    public void handleDeleteInvoice(ActionEvent actionEvent) {
        InvoiceDTO selected = tblInvoices.getSelectionModel().getSelectedItem();
        String invoiceId = (selected != null)
                ? selected.getInvoiceId()
                : (txtInvoiceId.getText() == null ? "" : txtInvoiceId.getText().trim());

        if (invoiceId.isEmpty()) {
            AlertUtil.showWarning("No Selection", "Please select an invoice to delete.");
            return;
        }

        if (AlertUtil.showConfirmation("Delete Invoice", "Are you sure you want to delete invoice " + invoiceId + "?")) {
            if (invoiceService.deleteInvoiceById(invoiceId)) {
                loadInvoices();
                AlertUtil.showInfo("Deleted", "Invoice " + invoiceId + " deleted.");
                handleClearForm(null);
            } else {
                AlertUtil.showError("Error", "Failed to delete invoice " + invoiceId + ".");
            }
        }
    }

    public void handleClearForm(ActionEvent actionEvent) {
        txtInvoiceId.clear();
        cmbRepairId.getSelectionModel().clearSelection();
        cmbRepairId.setValue(null);
        txtCustomerDevice.clear();
        cmbPaymentMethod.getSelectionModel().clearSelection();
        cmbPaymentMethod.setValue(null);
        cmbPaymentStatus.setValue("Pending");
        txtNotes.clear();
        resetCalculatedFields();
        tblInvoices.getSelectionModel().clearSelection();
    }

    // ==================== Filter, Search & Table Selection ====================

    public void handleFilterInvoices(ActionEvent actionEvent) {
        applyFilters();
    }

    public void handleSearchInvoices(KeyEvent keyEvent) {
        applyFilters();
    }

    public void handleResetFilter(ActionEvent actionEvent) {
        cmbFilterStatus.setValue("All Statuses");
        txtSearch.clear();
        if (filteredInvoices != null) {
            filteredInvoices.setPredicate(inv -> true);
        }
        tblInvoices.getSelectionModel().clearSelection();
    }

    private void applyFilters() {
        if (filteredInvoices == null) {
            return;
        }

        String selectedStatus = cmbFilterStatus.getValue();
        String keyword = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();

        filteredInvoices.setPredicate(inv -> {
            if (inv == null) {
                return false;
            }

            boolean matchStatus = selectedStatus == null
                    || selectedStatus.isBlank()
                    || "All Statuses".equalsIgnoreCase(selectedStatus)
                    || (inv.getPaymentStatus() != null && inv.getPaymentStatus().equalsIgnoreCase(selectedStatus));

            boolean matchKeyword = keyword.isEmpty()
                    || (inv.getInvoiceId() != null && inv.getInvoiceId().toLowerCase().contains(keyword))
                    || (inv.getRepairId() != null && inv.getRepairId().toLowerCase().contains(keyword))
                    || (inv.getCustomerDevice() != null && inv.getCustomerDevice().toLowerCase().contains(keyword));

            return matchStatus && matchKeyword;
        });
    }

    public void handleTableSelect(MouseEvent mouseEvent) {
        InvoiceDTO selected = tblInvoices.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }

        txtInvoiceId.setText(selected.getInvoiceId());
        cmbRepairId.setValue(selected.getRepairId());
        txtCustomerDevice.setText(selected.getCustomerDevice());
        txtPartsTotal.setText(String.format("%.2f", selected.getPartsTotal()));
        txtServiceFee.setText(String.format("%.2f", selected.getServiceFee()));
        txtDiscount.setText(String.format("%.2f", selected.getDiscount()));
        txtNetTotal.setText(String.format("%.2f", selected.getNetTotal()));
        txtPaidAmount.setText(String.format("%.2f", selected.getPaidAmount()));
        txtBalanceAmount.setText(String.format("%.2f", selected.getBalanceAmount()));
        cmbPaymentMethod.setValue(selected.getPaymentMethod());
        cmbPaymentStatus.setValue(selected.getPaymentStatus());
        txtNotes.setText(Objects.toString(selected.getNotes(), ""));
    }

    // ==================== Sidebar Navigation Handlers ====================

    public void handleNavDashboard(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/dashboard.fxml");
    }

    public void handleNavCustomers(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/customerView.fxml");
    }

    public void handleNavIntake(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/deviceIntakeView.fxml");
    }

    public void handleNavRepairs(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairManage.fxml");
    }

    public void handleNavParts(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/spareParts.fxml");
    }

    public void handleNavAllocation(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/partsAllocationView.fxml");
    }

    public void handleNavInvoices(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/invoiceAndPaymentView.fxml");
    }

    public void handleNavHistory(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/repairHistory.fxml");
    }

    public void handleNavReports(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/reportAndAnalytics.fxml");
    }

    public void handleLogout(ActionEvent actionEvent) {
        if (AlertUtil.showConfirmation("Logout", "Are you sure you want to logout?")) {
            SceneManager.switchPage("/view/LoginView.fxml");
        }
    }
}