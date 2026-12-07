package controller;

import DTO.CustomerDTO;
import javafx.event.ActionEvent;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import scene.SceneManager;
import service.CustomerService;
import service.impl.CustomerServiceimpl;
import util.AlertUtil;

public class CustomerViewController {
    public TextField txtCustomerId;
    public TextField txtFullName;
    public TextField txtEmail;
    public TextField txtPhone;
    public TextArea txtAddress;

    CustomerService service = new CustomerServiceimpl();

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
        //TODO
    }

    public void handleAddCustomer(ActionEvent actionEvent) {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setCustomerId(txtCustomerId.getText());
        customerDTO.setFullName(txtFullName.getText());
        customerDTO.setEmail(txtEmail.getText());
        customerDTO.setAddress(txtAddress.getText());
        customerDTO.setPhone(txtPhone.getText());

        boolean customerDataSaved = service.customerDataSaved(customerDTO);
        if (customerDataSaved){
            AlertUtil.showInfo("Data added Successful", "Do You Want to continue it, " + txtFullName.getText() + "!");
            SceneManager.switchPage("/view/spareParts.fxml");
        }
    }

    public void handleUpdateCustomer(ActionEvent actionEvent) {
        //TODO
    }

    public void handleDeleteCustomer(ActionEvent actionEvent) {
        //TODO
    }

    public void handleClearForm(ActionEvent actionEvent) {
        txtCustomerId.clear();
        txtFullName.clear();
        txtAddress.clear();
        txtEmail.clear();
        txtPhone.clear();
        txtCustomerId.requestFocus();
    }

    public void handleSearchCustomers(KeyEvent keyEvent) {
        //TODO
    }

    public void handleResetSearch(ActionEvent actionEvent) {
        //TODO
    }

    public void handleTableSelect(MouseEvent mouseEvent) {
        //TODO
    }
}
