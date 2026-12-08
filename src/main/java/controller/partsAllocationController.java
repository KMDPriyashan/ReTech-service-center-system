package controller;

import javafx.event.ActionEvent;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import scene.SceneManager;
import util.AlertUtil;

public class partsAllocationController {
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
        //TODO
    }

    public void handleNavHistory(ActionEvent actionEvent) {
        //TODO
    }

    public void handleNavReports(ActionEvent actionEvent) {
        //TODO
    }
    public void handleLogout(ActionEvent actionEvent) {
        if (AlertUtil.showConfirmation("Logout", "Are you sure you want to logout?")) {
            SceneManager.switchPage("/view/LoginView.fxml");
        }
    }

    public void handleRepairSelect(ActionEvent actionEvent) {
    }

    public void handlePartSelect(ActionEvent actionEvent) {
    }

    public void handleQtyChange(KeyEvent keyEvent) {
    }

    public void handleAllocatePart(ActionEvent actionEvent) {
    }

    public void handleUpdateAllocation(ActionEvent actionEvent) {
    }

    public void handleClearForm(ActionEvent actionEvent) {
    }

    public void handleRemoveAllocation(ActionEvent actionEvent) {
    }

    public void handleFilterAllocations(ActionEvent actionEvent) {
    }

    public void handleSearchAllocations(KeyEvent keyEvent) {
    }

    public void handleResetFilter(ActionEvent actionEvent) {
    }

    public void handleTableSelect(MouseEvent mouseEvent) {
    }
}
