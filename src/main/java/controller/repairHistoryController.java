package controller;

import DTO.RepairHistoryDTO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import scene.SceneManager;
import service.RepairHistoryService;
import service.impl.RepairHistoryServiceImpl;
import util.AlertUtil;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class repairHistoryController {

    // Filter & Search Controls
    @FXML public TextField txtSearchHistory;
    @FXML public ComboBox<String> cmbFilterStatus;
    @FXML public DatePicker dpFromDate;
    @FXML public DatePicker dpToDate;

    // Action Buttons
    @FXML public Button btnApplyFilter;
    @FXML public Button btnResetFilter;
    @FXML public Button btnRefreshHistory;

    // Table & Summary Controls
    @FXML public Label lblTotalRecords;
    @FXML public TableView<RepairHistoryDTO> tblRepairHistory;
    @FXML public TableColumn<RepairHistoryDTO, String> colRepairId;
    @FXML public TableColumn<RepairHistoryDTO, String> colCustomerName;
    @FXML public TableColumn<RepairHistoryDTO, String> colDeviceModel;
    @FXML public TableColumn<RepairHistoryDTO, String> colTechnician;
    @FXML public TableColumn<RepairHistoryDTO, String> colStatus;
    @FXML public TableColumn<RepairHistoryDTO, LocalDate> colCompletedDate;
    @FXML public TableColumn<RepairHistoryDTO, String> colPartsUsed;
    @FXML public TableColumn<RepairHistoryDTO, Double> colTotalCost;

    @FXML public TextField txtSelectedRepairId;
    @FXML public TextField txtPaymentSummary;
    @FXML public TextArea txtServiceNotes;

    private final RepairHistoryService repairHistoryService = new RepairHistoryServiceImpl();
    private final ObservableList<RepairHistoryDTO> historyObservableList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        setupFilterComboBox();
        setupTableColumns();
        tblRepairHistory.setItems(historyObservableList);
        loadRepairHistory();
    }

    private void setupFilterComboBox() {
        ObservableList<String> statuses = FXCollections.observableArrayList(
                "All Statuses",
                "Completed",
                "Delivered",
                "In Progress",
                "Pending",
                "Cancelled"
        );
        cmbFilterStatus.setItems(statuses);
        cmbFilterStatus.setValue("All Statuses");
    }

    private void setupTableColumns() {
        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomerName.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        colDeviceModel.setCellValueFactory(new PropertyValueFactory<>("deviceModel"));
        colTechnician.setCellValueFactory(new PropertyValueFactory<>("technician"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colCompletedDate.setCellValueFactory(new PropertyValueFactory<>("completedDate"));
        colPartsUsed.setCellValueFactory(new PropertyValueFactory<>("partsUsed"));
        colTotalCost.setCellValueFactory(new PropertyValueFactory<>("totalCost"));
    }

    private void loadRepairHistory() {
        List<RepairHistoryDTO> list = repairHistoryService.getAllRepairHistory();
        historyObservableList.setAll(list != null ? list : FXCollections.emptyObservableList());
        updateRecordCount();
    }

    public void handleSearchHistory(KeyEvent keyEvent) {
        applyServiceFilters();
    }

    public void handleFilterHistory(ActionEvent actionEvent) {
        applyServiceFilters();
    }

    public void handleResetFilter(ActionEvent actionEvent) {
        txtSearchHistory.clear();
        cmbFilterStatus.setValue("All Statuses");
        dpFromDate.setValue(null);
        dpToDate.setValue(null);
        loadRepairHistory();
        clearSelectedSummary();
        tblRepairHistory.getSelectionModel().clearSelection();
    }

    public void handleRefreshHistory(ActionEvent actionEvent) {
        loadRepairHistory();
        clearSelectedSummary();
    }

    private void applyServiceFilters() {
        String keyword = txtSearchHistory.getText() == null ? "" : txtSearchHistory.getText().trim();
        String status = cmbFilterStatus.getValue();
        LocalDate fromDate = dpFromDate.getValue();
        LocalDate toDate = dpToDate.getValue();

        List<RepairHistoryDTO> filtered = repairHistoryService.searchAndFilterHistory(
                keyword,
                status,
                fromDate,
                toDate
        );

        historyObservableList.setAll(filtered != null ? filtered : FXCollections.emptyObservableList());
        updateRecordCount();
    }

    // Repair ID එකකින් history record එකක් load කරන්න අවශ්‍ය වුණොත් use කරන්න
    public void loadHistoryByRepairId(String repairId) {
        RepairHistoryDTO dto = repairHistoryService.findHistoryByRepairId(repairId);
        if (dto != null) {
            historyObservableList.setAll(dto);
            populateSelectedSummary(dto);
        } else {
            historyObservableList.clear();
            clearSelectedSummary();
        }
        updateRecordCount();
    }

    // Repair completion/archive එකේදී history record එකක් save කරන්න ඕන නම් use කරන්න
    public boolean saveRepairHistoryRecord(RepairHistoryDTO historyDTO) {
        boolean saved = repairHistoryService.saveHistory(historyDTO);
        if (saved) {
            loadRepairHistory();
        }
        return saved;
    }

    private void updateRecordCount() {
        int count = historyObservableList.size();
        lblTotalRecords.setText(count + (count == 1 ? " Record" : " Records"));
    }

    private void populateSelectedSummary(RepairHistoryDTO selected) {
        txtSelectedRepairId.setText(Objects.toString(selected.getRepairId(), ""));
        txtPaymentSummary.setText(Objects.toString(selected.getPaymentSummary(), "-"));
        txtServiceNotes.setText(Objects.toString(selected.getServiceNotes(), ""));
    }

    private void clearSelectedSummary() {
        txtSelectedRepairId.clear();
        txtPaymentSummary.clear();
        txtServiceNotes.clear();
    }

    public void handleTableSelect(MouseEvent mouseEvent) {
        RepairHistoryDTO selected = tblRepairHistory.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        populateSelectedSummary(selected);
    }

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
        SceneManager.switchPage("/view/invoiceAndPayment.fxml");
    }

    public void handleNavHistory(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/repairHistoryView.fxml");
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