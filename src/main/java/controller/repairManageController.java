package controller;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import scene.SceneManager;
import service.ManageRepairService;
import service.impl.ManageRepairServiceimpl;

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


    ManageRepairService service = new ManageRepairServiceimpl();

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
        //TODO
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

    public void handleTableSelect(MouseEvent mouseEvent) {
    }
}
