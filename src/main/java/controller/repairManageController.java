package controller;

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
    public TableColumn colEstDate;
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
        colEstDate.setCellValueFactory(new PropertyValueFactory<>("estimatedCompletionDate"));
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
            txtServiceCharge.setText(String.valueOf(selected.getserviceCharge()));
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
        //TODO
    }

    public void handleNavInvoices(ActionEvent actionEvent) {
        //TODO
    }

    public void handleNavHistory(ActionEvent actionEvent) {
        //TODO
    }

    public void handleNavReports(ActionEvent actionEvent) {
        //TODO
    }

    public void handleUpdateRepair(ActionEvent actionEvent) {
    }

    public void handleClearForm(ActionEvent actionEvent) {
    }

    public void handleCancelRepair(ActionEvent actionEvent) {
    }

    public void handleFilterRepairs(ActionEvent actionEvent) {
    }

    public void handleSearchRepairs(KeyEvent keyEvent) {
    }

    public void handleResetFilter(ActionEvent actionEvent) {
    }

    public void handleLogout(ActionEvent actionEvent) {
        if (AlertUtil.showConfirmation("Logout", "Are you sure you want to logout?")) {
            SceneManager.switchPage("/view/LoginView.fxml");
        }
    }
}
