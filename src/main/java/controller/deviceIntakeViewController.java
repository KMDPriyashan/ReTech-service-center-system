package controller;

import javafx.event.ActionEvent;
import scene.SceneManager;

public class deviceIntakeViewController {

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
        //TODO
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

    public void handleLogout(ActionEvent actionEvent) {
        //TODO
    }

    public void handleClearForm(ActionEvent actionEvent) {
        //TODO
    }

    public void handleRegisterRepair(ActionEvent actionEvent) {
        //TODO
    }
}
