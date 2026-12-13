package controller;

import javafx.event.ActionEvent;
import scene.SceneManager;

public class dashboardController {
    public void handleNavDashboardOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/dashboard.fxml");
    }

    public void handleNavCustomersOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/customerView.fxml");
    }

    public void handleNavIntakeOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/deviceIntakeView.fxml");
    }

    public void handleNavRepairsOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/RepairManage.fxml");
    }

    public void handleNavPartsOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/spareParts.fxml");
    }

    public void handleNavAllocationOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/partsAllocationView.fxml");
    }

    public void handleNavInvoicesOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/invoiceAndPayment.fxml");
    }

    public void handleNavHistoryOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/repairHistory.fxml");
    }

    public void handleNavReportsOnAction(ActionEvent actionEvent) {
    }

    public void handleLogoutOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/LoginView.fxml");
    }

    public void handleTableNavRepairsOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/deviceIntakeView.fxml");
    }

    public void handleRefreshOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/dashboard.fxml");
    }
}
