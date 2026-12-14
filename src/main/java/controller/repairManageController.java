package controller;

import DTO.CustomerDTO;
import DTO.ManageRepairDTO;
import DTO.RepairDTO;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import scene.SceneManager;
import service.ManageRepairService;
import service.impl.ManageRepairServiceimpl;
import util.AlertUtil;

import java.util.List;

public class repairManageController {

    public TextField txtRepairId;
    public TextField txtCustomerName;
    public TextField txtDeviceSummary;

    public ComboBox cmbStatus;
    public ComboBox cmbTechnician;

    public TextField txtServiceCharge;
    public TextArea txtDiagnosisNotes;

    public TableColumn colRepairId;
    public TableColumn colCustomer;
    public TableColumn colDevice;
    public TableColumn colTechnician;
    public TableColumn colCharge;
    public TableColumn colStatus;

    public TableView tblRepairs;

    public Label lblActiveRepairsBadge;
    public ComboBox<String> cmbFilterStatus;
    public TextField txtSearch;

    private final ObservableList<ManageRepairDTO> masterRepairList = FXCollections.observableArrayList();
    private FilteredList<ManageRepairDTO> filteredRepairs;

    ManageRepairService service = new ManageRepairServiceimpl();

    @FXML
    public void initialize() {
        setupComboBoxes();
        setupTableColumns();
        loadAllRepairs();
    }

    private void setupComboBoxes() {
        ObservableList<String> statuses = FXCollections.observableArrayList(
                "Received",
                "Diagnosing",
                "In Progress",
                "Ready for Collection",
                "Collected",
                "Cancelled"
        );
        cmbStatus.setItems(statuses);

        ObservableList<String> filterStatuses = FXCollections.observableArrayList("All Statuses");
        filterStatuses.addAll(statuses);
        cmbFilterStatus.setItems(filterStatuses);
        cmbFilterStatus.setValue("All Statuses");

        cmbTechnician.setItems(FXCollections.observableArrayList(
                "Kasun Perera",
                "Nimal Silva",
                "Tharindu Fernando",
                "Dilshan Jayawardena"
        ));
    }

    private void setupTableColumns() {

        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("device"));
        colTechnician.setCellValueFactory(new PropertyValueFactory<>("assignedTechnician"));
        colCharge.setCellValueFactory(new PropertyValueFactory<>("serviceCharge"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("repairStatus"));
    }

    private void loadAllRepairs() {
        List<ManageRepairDTO> manageRepairDTOList = service.getAllRepairs();

        masterRepairList.setAll(manageRepairDTOList);
        filteredRepairs = new FilteredList<>(masterRepairList, p -> true);
        tblRepairs.setItems(filteredRepairs);

        long activeCount = masterRepairList.stream()
                .filter(r -> !"Collected".equalsIgnoreCase(r.getRepairStatus())
                        && !"Cancelled".equalsIgnoreCase(r.getRepairStatus()))
                .count();

        if (lblActiveRepairsBadge != null) {
            lblActiveRepairsBadge.setText("Active Repairs: " + activeCount);
        }
    }

    public void handleTableSelect(MouseEvent mouseEvent) {
        ManageRepairDTO selected = (ManageRepairDTO) tblRepairs.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtRepairId.setText(selected.getRepairId());
            txtCustomerName.setText(selected.getCustomerName() + " - " + selected.getCustomerName());
            txtDeviceSummary.setText(selected.getDevice());
            cmbStatus.setValue(selected.getRepairStatus());
            cmbTechnician.setValue(selected.getAssignedTechnician());
            txtServiceCharge.setText(String.valueOf(selected.getServiceCharge()));
            txtDiagnosisNotes.setText(selected.getTechnicianNotes() != null ? selected.getTechnicianNotes() : "");
        }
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

    public void handleUpdateRepair(ActionEvent actionEvent) {
        ManageRepairDTO manageRepairDTO = new ManageRepairDTO();

        manageRepairDTO.setRepairId(txtRepairId.getText());
        manageRepairDTO.setCustomerName(txtCustomerName.getText());
        manageRepairDTO.setDevice(txtDeviceSummary.getText());
        manageRepairDTO.setRepairStatus(cmbStatus.getValue().toString());
        manageRepairDTO.setAssignedTechnician(cmbTechnician.getValue().toString());
        manageRepairDTO.setServiceCharge(Double.parseDouble(txtServiceCharge.getText()));
        manageRepairDTO.setTechnicianNotes(txtDiagnosisNotes.getText());

        boolean updateSaved = service.updateRapairDataSaved(manageRepairDTO);
        if (updateSaved){
            AlertUtil.showInfo("Data updated Successful", "Do You Want to continue it, " + txtCustomerName.getText() + "!");
            SceneManager.switchPage("/view/RepairManage.fxml");
        }
    }

    public void handleClearForm(ActionEvent actionEvent) {
        txtRepairId.clear();
        txtCustomerName.clear();
        txtDeviceSummary.clear();

        cmbStatus.getSelectionModel().clearSelection();
        cmbStatus.setValue(null);

        cmbTechnician.getSelectionModel().clearSelection();
        cmbTechnician.setValue(null);

        txtServiceCharge.clear();
        txtDiagnosisNotes.clear();
        txtRepairId.requestFocus();
    }

    public void handleCancelRepair(ActionEvent actionEvent) {

        String repairId = txtRepairId.getText();

        boolean deleted = service.deleteRepairData(repairId);
        if (deleted){
            AlertUtil.showInfo("Repair deleted Successful", "Do You Want to continue it, " + txtRepairId.getText() + "!");
            SceneManager.switchPage("/view/customerView.fxml");
        }
    }

    public void handleFilterRepairs(ActionEvent actionEvent) {
        applyFilters();
    }

    public void handleSearchRepairs(KeyEvent keyEvent) {
        applyFilters();
    }

    public void handleResetFilter(ActionEvent actionEvent) {
        cmbFilterStatus.setValue("All Statuses");
        txtSearch.clear();

        if (filteredRepairs != null) {
            filteredRepairs.setPredicate(repair -> true);
        }

        tblRepairs.getSelectionModel().clearSelection();
    }

    private void applyFilters() {
        if (filteredRepairs == null) {
            return;
        }

        String selectedStatus = cmbFilterStatus.getValue();
        String keyword = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();

        filteredRepairs.setPredicate(repair -> {

            boolean matchStatus = (selectedStatus == null || "All Statuses".equalsIgnoreCase(selectedStatus))
                    || (repair.getRepairStatus() != null && repair.getRepairStatus().equalsIgnoreCase(selectedStatus));

            boolean matchKeyword = keyword.isEmpty()
                    || (repair.getRepairId() != null && repair.getRepairId().toLowerCase().contains(keyword))
                    || (repair.getCustomerName() != null && repair.getCustomerName().toLowerCase().contains(keyword))
                    || (repair.getDevice() != null && repair.getDevice().toLowerCase().contains(keyword))
                    || (repair.getAssignedTechnician() != null && repair.getAssignedTechnician().toLowerCase().contains(keyword));

            return matchStatus && matchKeyword;
        });
    }

    public void handleLogout(ActionEvent actionEvent) {
        if (AlertUtil.showConfirmation("Logout", "Are you sure you want to logout?")) {
            SceneManager.switchPage("/view/LoginView.fxml");
        }
    }
}
