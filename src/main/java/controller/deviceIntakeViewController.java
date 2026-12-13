package controller;

import DTO.RepairDTO;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import scene.SceneManager;
import service.RepairService;
import service.impl.RepairServiceimpl;
import util.AlertUtil;

public class deviceIntakeViewController {

    public TextField txtRepairId;
    public ComboBox cmbCustomer;
    public ComboBox cmbDeviceType;
    public TextField txtBrand;
    public TextField txtModel;
    public TextField txtSerialNumber;
    public DatePicker dpReceivedDate;
    public DatePicker dpEstimatedDate;
    public ComboBox cmbTechnician;
    public TextField txtEstimatedCharge;
    public TextArea txtReportedFault;

    public Button btnClear;
    public Button btnRegisterRepair;
    RepairService service = new RepairServiceimpl();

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
        //TODO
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
        RepairDTO repairDTO = new RepairDTO();

        repairDTO.setRepairId(txtRepairId.getText());
        repairDTO.setCustomerId(cmbCustomer.getValue().toString());
        repairDTO.setDeviceType(cmbDeviceType.getValue().toString());
        repairDTO.setBrand(txtBrand.getText());
        repairDTO.setModel(txtModel.getText());
        repairDTO.setSerialNumber(txtSerialNumber.getText());
        repairDTO.setReceivedDate(dpReceivedDate.getValue());
        repairDTO.setEstimatedCompletionDate(dpEstimatedDate.getValue());
        repairDTO.setAssignedTechnician(cmbTechnician.getValue().toString());
        repairDTO.setServiceCharge(Double.parseDouble(txtEstimatedCharge.getText()));
        repairDTO.setTechnicianNotes(txtReportedFault.getText());

        boolean repairDataSaved = service.repairDataSaved(repairDTO);
        if (repairDataSaved){
            AlertUtil.showInfo("Data added Successful", "Do You Want to continue it, " + txtBrand.getText() + "!");
            SceneManager.switchPage("/view/spareParts.fxml");
        }

    }
}
