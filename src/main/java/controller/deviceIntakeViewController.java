package controller;

import DTO.RepairDTO;
import db.HibernateUtil;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import org.hibernate.Session;
import org.hibernate.query.Query;
import scene.SceneManager;
import service.RepairService;
import service.impl.RepairServiceimpl;
import util.AlertUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class deviceIntakeViewController {

    @FXML public TextField txtRepairId;
    @FXML public ComboBox<String> cmbCustomer;
    @FXML public ComboBox<String> cmbDeviceType;
    @FXML public TextField txtBrand;
    @FXML public TextField txtModel;
    @FXML public TextField txtSerialNumber;
    @FXML public DatePicker dpReceivedDate;
    @FXML public DatePicker dpEstimatedDate;
    @FXML public ComboBox<String> cmbTechnician;
    @FXML public TextField txtEstimatedCharge;
    @FXML public TextArea txtReportedFault;

    @FXML public Button btnClear;
    @FXML public Button btnRegisterRepair;

    // Intake Table & Columns
    @FXML public TableView<RepairDTO> tblIntakeRepairs;
    @FXML public TableColumn<RepairDTO, String> colRepairId;
    @FXML public TableColumn<RepairDTO, String> colCustomerId;
    @FXML public TableColumn<RepairDTO, String> colDeviceType;
    @FXML public TableColumn<RepairDTO, String> colBrand;
    @FXML public TableColumn<RepairDTO, String> colModel;
    @FXML public TableColumn<RepairDTO, String> colSerialNumber;
    @FXML public TableColumn<RepairDTO, LocalDate> colReceivedDate;
    @FXML public TableColumn<RepairDTO, LocalDate> colEstimatedDate;
    @FXML public TableColumn<RepairDTO, String> colTechnician;
    @FXML public TableColumn<RepairDTO, Double> colEstimatedCharge;

    private final RepairService service = new RepairServiceimpl();

    // Tab switch කළාම data instant පෙන්නන්න persistent lists
    private static final ObservableList<RepairDTO> persistentRepairList = FXCollections.observableArrayList();
    private static final ObservableList<String> persistentCustomerItems = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        setupComboBoxes();
        setupTableColumns();

        if (cmbCustomer != null) {
            cmbCustomer.setItems(persistentCustomerItems);
        }

        if (tblIntakeRepairs != null) {
            tblIntakeRepairs.setItems(persistentRepairList);
        }

        if (dpReceivedDate != null && dpReceivedDate.getValue() == null) {
            dpReceivedDate.setValue(LocalDate.now());
        }

        Platform.runLater(() -> {
            loadCustomersToComboBox();
            loadRepairsToTable();
        });
    }

    private void setupComboBoxes() {
        if (cmbDeviceType != null && cmbDeviceType.getItems().isEmpty()) {
            cmbDeviceType.setItems(FXCollections.observableArrayList(
                    "Laptop",
                    "Desktop",
                    "Smartphone",
                    "Tablet",
                    "Printer"
            ));
        }

        if (cmbTechnician != null && cmbTechnician.getItems().isEmpty()) {
            cmbTechnician.setItems(FXCollections.observableArrayList(
                    "Lahiru Silva",
                    "Kavindu Rajapaksha",
                    "Sahan Madushanka"
            ));
        }
    }

    public void loadCustomersToComboBox() {
        if (cmbCustomer == null) {
            return;
        }

        List<String> customerLabels = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                    "SELECT c.customerId, c.fullName FROM CustomerEntity c ORDER BY c.customerId ASC",
                    Object[].class
            );

            for (Object[] row : query.list()) {
                String id = row[0] != null ? String.valueOf(row[0]).trim() : "";
                String name = row[1] != null ? String.valueOf(row[1]).trim() : "";
                if (!name.isEmpty()) {
                    customerLabels.add(!id.isEmpty() ? id + " - " + name : name);
                } else if (!id.isEmpty()) {
                    customerLabels.add(id);
                }
            }

            persistentCustomerItems.setAll(customerLabels);
        } catch (Exception e) {
            System.err.println("Error loading customers into dropdown: " + e.getMessage());
            e.printStackTrace();
        }

        if (cmbCustomer.getItems() != persistentCustomerItems) {
            cmbCustomer.setItems(persistentCustomerItems);
        }
    }

    private String extractCustomerId(String selectedValue) {
        if (selectedValue == null || selectedValue.trim().isEmpty()) {
            return "";
        }
        String trimmed = selectedValue.trim();
        int dashIndex = trimmed.indexOf(" - ");
        return dashIndex > 0 ? trimmed.substring(0, dashIndex).trim() : trimmed;
    }

    private void setupTableColumns() {
        if (colRepairId != null) colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        if (colCustomerId != null) colCustomerId.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        if (colDeviceType != null) colDeviceType.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        if (colBrand != null) colBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));
        if (colModel != null) colModel.setCellValueFactory(new PropertyValueFactory<>("model"));
        if (colSerialNumber != null) colSerialNumber.setCellValueFactory(new PropertyValueFactory<>("serialNumber"));
        if (colReceivedDate != null) colReceivedDate.setCellValueFactory(new PropertyValueFactory<>("receivedDate"));
        if (colEstimatedDate != null) colEstimatedDate.setCellValueFactory(new PropertyValueFactory<>("estimatedCompletionDate"));
        if (colTechnician != null) colTechnician.setCellValueFactory(new PropertyValueFactory<>("assignedTechnician"));
        if (colEstimatedCharge != null) colEstimatedCharge.setCellValueFactory(new PropertyValueFactory<>("serviceCharge"));
    }

    public void loadRepairsToTable() {
        if (tblIntakeRepairs == null) {
            return;
        }

        List<RepairDTO> fetchedList = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Object[]> query = session.createQuery(
                    "SELECT r.repairId, r.customerId, r.deviceType, r.brand, r.model, r.serialNumber, " +
                            "r.receivedDate, r.estimatedCompletionDate, r.assignedTechnician, r.serviceCharge, r.technicianNotes " +
                            "FROM RepairEntity r ORDER BY r.repairId DESC",
                    Object[].class
            );

            for (Object[] row : query.list()) {
                RepairDTO dto = new RepairDTO();
                dto.setRepairId(row[0] != null ? String.valueOf(row[0]) : "");
                dto.setCustomerId(row[1] != null ? String.valueOf(row[1]) : "");
                dto.setDeviceType(row[2] != null ? String.valueOf(row[2]) : "");
                dto.setBrand(row[3] != null ? String.valueOf(row[3]) : "");
                dto.setModel(row[4] != null ? String.valueOf(row[4]) : "");
                dto.setSerialNumber(row[5] != null ? String.valueOf(row[5]) : "");
                dto.setReceivedDate(row[6] instanceof LocalDate ? (LocalDate) row[6] : null);
                dto.setEstimatedCompletionDate(row[7] instanceof LocalDate ? (LocalDate) row[7] : null);
                dto.setAssignedTechnician(row[8] != null ? String.valueOf(row[8]) : "");
                dto.setServiceCharge(row[9] instanceof Number ? ((Number) row[9]).doubleValue() : 0.0);
                dto.setTechnicianNotes(row[10] != null ? String.valueOf(row[10]) : "");
                fetchedList.add(dto);
            }

            persistentRepairList.setAll(fetchedList);
        } catch (Exception e) {
            System.err.println("Error loading intake repairs table: " + e.getMessage());
            e.printStackTrace();
        }

        if (tblIntakeRepairs.getItems() != persistentRepairList) {
            tblIntakeRepairs.setItems(persistentRepairList);
        }
        tblIntakeRepairs.refresh();
    }

    public void handleTableSelect(MouseEvent mouseEvent) {
        if (tblIntakeRepairs == null) return;
        RepairDTO selected = tblIntakeRepairs.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        txtRepairId.setText(Objects.toString(selected.getRepairId(), ""));
        cmbCustomer.setValue(selected.getCustomerId());
        cmbDeviceType.setValue(selected.getDeviceType());
        txtBrand.setText(Objects.toString(selected.getBrand(), ""));
        txtModel.setText(Objects.toString(selected.getModel(), ""));
        txtSerialNumber.setText(Objects.toString(selected.getSerialNumber(), ""));
        dpReceivedDate.setValue(selected.getReceivedDate());
        dpEstimatedDate.setValue(selected.getEstimatedCompletionDate());
        cmbTechnician.setValue(selected.getAssignedTechnician());
        txtEstimatedCharge.setText(String.valueOf(selected.getServiceCharge()));
        txtReportedFault.setText(Objects.toString(selected.getTechnicianNotes(), ""));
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

    public void handleClearForm(ActionEvent actionEvent) {
        txtRepairId.clear();
        txtBrand.clear();
        txtModel.clear();
        txtEstimatedCharge.clear();
        txtSerialNumber.clear();
        txtReportedFault.clear();

        cmbCustomer.getSelectionModel().clearSelection();
        cmbCustomer.setValue(null);

        cmbDeviceType.getSelectionModel().clearSelection();
        cmbDeviceType.setValue(null);

        cmbTechnician.getSelectionModel().clearSelection();
        cmbTechnician.setValue(null);

        dpEstimatedDate.setValue(null);
        dpReceivedDate.setValue(null);
        txtRepairId.requestFocus();
    }

    public void handleRegisterRepair(ActionEvent actionEvent) {
        if (txtRepairId.getText() == null || txtRepairId.getText().trim().isEmpty()) {
            AlertUtil.showWarning("Validation", "Please enter Repair ID.");
            return;
        }

        double serviceCharge = 0.0;
        if (txtEstimatedCharge.getText() != null && !txtEstimatedCharge.getText().trim().isEmpty()) {
            try {
                serviceCharge = Double.parseDouble(txtEstimatedCharge.getText().trim());
            } catch (NumberFormatException e) {
                AlertUtil.showWarning("Invalid Charge", "Please enter a valid number for Estimated Charge.");
                return;
            }
        }

        String selectedCustomer = cmbCustomer.getValue() != null ? cmbCustomer.getValue().toString() : "";

        RepairDTO repairDTO = new RepairDTO();
        repairDTO.setRepairId(txtRepairId.getText().trim());
        repairDTO.setCustomerId(extractCustomerId(selectedCustomer));
        repairDTO.setDeviceType(cmbDeviceType.getValue() != null ? cmbDeviceType.getValue().toString() : "");
        repairDTO.setBrand(txtBrand.getText() != null ? txtBrand.getText().trim() : "");
        repairDTO.setModel(txtModel.getText() != null ? txtModel.getText().trim() : "");
        repairDTO.setSerialNumber(txtSerialNumber.getText() != null ? txtSerialNumber.getText().trim() : "");
        repairDTO.setReceivedDate(dpReceivedDate.getValue());
        repairDTO.setEstimatedCompletionDate(dpEstimatedDate.getValue());
        repairDTO.setAssignedTechnician(cmbTechnician.getValue() != null ? cmbTechnician.getValue().toString() : "");
        repairDTO.setServiceCharge(serviceCharge);
        repairDTO.setTechnicianNotes(txtReportedFault.getText() != null ? txtReportedFault.getText().trim() : "");

        boolean repairDataSaved = service.repairDataSaved(repairDTO);
        if (repairDataSaved) {
            loadRepairsToTable();
            AlertUtil.showInfo("Data added Successful", "Do You Want to continue it, " + txtBrand.getText() + "!");
            SceneManager.switchPage("/view/spareParts.fxml");
        } else {
            AlertUtil.showError("Error", "Failed to register repair.");
        }
    }
}