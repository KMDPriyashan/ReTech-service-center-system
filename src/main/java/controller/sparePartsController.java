package controller;

import javafx.event.ActionEvent;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import scene.SceneManager;
import util.AlertUtil;

public class sparePartsController {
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

    public void handleLogout(ActionEvent actionEvent) {
        if (AlertUtil.showConfirmation("Logout", "Are you sure you want to logout?")) {
            SceneManager.switchPage("/view/LoginView.fxml");
        }
    }

    public void handleSavePart(ActionEvent actionEvent) {
        //TODO
    }

    public void handleUpdatePart(ActionEvent actionEvent) {
        //TODO
    }

    public void handleClearForm(ActionEvent actionEvent) {
        //TODO
    }

    public void handleDeletePart(ActionEvent actionEvent) {
        //TODO
    }

    public void handleFilterParts(ActionEvent actionEvent) {
        //TODO
    }

    public void handleSearchParts(KeyEvent keyEvent) {
        //TODO
    }

    public void handleResetFilter(ActionEvent actionEvent) {
        //TODO
    }

    public void handleTableSelect(MouseEvent mouseEvent) {
        //TODO
    }
}
