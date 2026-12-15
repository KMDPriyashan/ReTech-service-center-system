package controller;

import DTO.CustomerDTO;
import DTO.SparePartsDTO;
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
import service.CustomerService;
import service.impl.CustomerServiceimpl;
import util.AlertUtil;

import java.util.List;

public class CustomerViewController {
    public TextField txtCustomerId;
    public TextField txtFullName;
    public TextField txtEmail;
    public TextField txtPhone;
    public TextArea txtAddress;
    public TableView tblCustomers;
    public TableColumn colCustomerId;
    public TableColumn colFullName;
    public TableColumn colEmail;
    public TableColumn colPhone;
    public TableColumn colAddress;

    private final ObservableList<CustomerDTO> masterCustomerList = FXCollections.observableArrayList();
    public TextField txtSearch;
    public Button btnResetSearch;
    private FilteredList<CustomerDTO> filteredCustomers;

    CustomerService service = new CustomerServiceimpl();

    @FXML
    public void initialize(){
        loadAllCustomer();
        setupTableColumns();
    }

    private void setupTableColumns() {
        colCustomerId.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colFullName.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
    }

    private void loadAllCustomer() {
        List<CustomerDTO> sparePartsDTOList = service.getAllParts();
        masterCustomerList.setAll(sparePartsDTOList);

        filteredCustomers = new FilteredList<>(masterCustomerList, parts -> true);
        tblCustomers.setItems(filteredCustomers);
    }

    public void handleTableSelect(MouseEvent mouseEvent) {
        CustomerDTO selected = (CustomerDTO) tblCustomers.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtCustomerId.setText(selected.getCustomerId());
            txtFullName.setText(selected.getFullName());
            txtEmail.setText(selected.getEmail());
            txtPhone.setText(selected.getPhone());
            txtAddress.setText(selected.getAddress());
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

    public void handleLogout(ActionEvent actionEvent) {
        if (AlertUtil.showConfirmation("Logout", "Are you sure you want to logout?")) {
            SceneManager.switchPage("/view/LoginView.fxml");
        }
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
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setCustomerId(txtCustomerId.getText());
        customerDTO.setFullName(txtFullName.getText());
        customerDTO.setEmail(txtEmail.getText());
        customerDTO.setAddress(txtAddress.getText());
        customerDTO.setPhone(txtPhone.getText());

        boolean updateSaved = service.updateCustomerDataSaved(customerDTO);
        if (updateSaved){
            AlertUtil.showInfo("Data updated Successful", "Do You Want to continue it, " + txtFullName.getText() + "!");
            SceneManager.switchPage("/view/customerView.fxml");
        }
    }

    public void handleDeleteCustomer(ActionEvent actionEvent) {
        CustomerDTO customerDTO = new CustomerDTO();

        customerDTO.setCustomerId(txtCustomerId.getText());
        customerDTO.setFullName(txtFullName.getText());
        customerDTO.setEmail(txtEmail.getText());
        customerDTO.setAddress(txtAddress.getText());
        customerDTO.setPhone(txtPhone.getText());

        boolean deleted = service.deleteCustomer(customerDTO);
        if (deleted){
            AlertUtil.showInfo("User deleted Successful", "Do You Want to continue it, " + txtFullName.getText() + "!");
            SceneManager.switchPage("/view/customerView.fxml");
        }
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
        if (filteredCustomers == null) {
            return;
        }

        String keyword = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();

        filteredCustomers.setPredicate(customer -> {
            // Search box එක හිස් නම් සියලුම customers පෙන්නනවා
            if (keyword.isEmpty()) {
                return true;
            }

            // Customer ID, Name, Phone, Email, Address වලින් match වෙනවද බලනවා
            boolean matchId = customer.getCustomerId() != null
                    && customer.getCustomerId().toLowerCase().contains(keyword);

            boolean matchName = customer.getFullName() != null
                    && customer.getFullName().toLowerCase().contains(keyword);

            boolean matchPhone = customer.getPhone() != null
                    && customer.getPhone().toLowerCase().contains(keyword);

            boolean matchEmail = customer.getEmail() != null
                    && customer.getEmail().toLowerCase().contains(keyword);

            return matchId || matchName || matchPhone || matchEmail;
        });
    }

    public void handleResetSearch(ActionEvent actionEvent) {
        txtSearch.clear();

        if (filteredCustomers != null) {
            filteredCustomers.setPredicate(customer -> true);
        }
        tblCustomers.getSelectionModel().clearSelection();
    }

}
