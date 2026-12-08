package controller;

import DTO.ManageRepairDTO;
import DTO.SparePartsDTO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableArray;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import scene.SceneManager;
import service.SparePartsService;
import service.impl.SparePartsServiceimpl;
import util.AlertUtil;

import java.util.List;

public class sparePartsController {

    public TextField txtPartId;
    public TextField txtPartName;
    public TextField txtCompatibleModel;
    public TextField txtQuantity;
    public TextField txtReorderLevel;
    public TextField txtUnitPrice;
    public TextField txtSupplier;
    public ComboBox<String> cmbCategory;
    
    public TableView tblSpareParts;
    public TableColumn colPartId;
    public TableColumn colPartName;
    public TableColumn colCategory;
    public TableColumn colModel;
    public TableColumn colQuantity;
    public TableColumn colUnitPrice;
    public TableColumn colSupplier;
    public ComboBox cmbFilterCategory;
    public TextField txtSearch;
    public Button btnSavePart;
    public Button btnUpdatePart;
    public Button btnClear;
    public Button btnDeletePart;



    private final ObservableList<SparePartsDTO> masterPartsList = FXCollections.observableArrayList();
    private FilteredList<SparePartsDTO> filteredSpareParts;

    SparePartsService service = new SparePartsServiceimpl();

    @FXML
    public void initialize(){
        sparePartsCategory();
        loadAllSpareParts();
        setupTableColumns();
    }

    private void sparePartsCategory() {
        ObservableList<String> category = FXCollections.observableArrayList(
                "Display / Screen",
                "Battery",
                "Charging Port / Flex",
                "Motherboard / IC",
                "Keyboard",
                "RAM / Memory"
        );
        cmbCategory.setItems(category);
    }

    public void setupTableColumns(){
        colPartId.setCellValueFactory(new PropertyValueFactory<>("code"));
        colPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colModel.setCellValueFactory(new PropertyValueFactory<>("compatibleModel"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colSupplier.setCellValueFactory(new PropertyValueFactory<>("supplier"));
    }

    private void loadAllSpareParts(){
        List<SparePartsDTO> sparePartsDTOList = service.getAllParts();
        masterPartsList.setAll(sparePartsDTOList);

        filteredSpareParts = new FilteredList<>(masterPartsList, parts -> true);
        tblSpareParts.setItems(filteredSpareParts);
    }

    public void handleTableSelect(MouseEvent mouseEvent) {
        SparePartsDTO selected = (SparePartsDTO) tblSpareParts.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtPartId.setText(selected.getCode());
            txtPartName.setText(selected.getPartName());
            cmbCategory.setValue(selected.getCategory());
            txtCompatibleModel.setText(selected.getCompatibleModel());
            txtQuantity.setText(String.valueOf(selected.getQuantity()));
            txtUnitPrice.setText(String.valueOf(selected.getUnitPrice()));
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

    public void handleLogout(ActionEvent actionEvent) {
        if (AlertUtil.showConfirmation("Logout", "Are you sure you want to logout?")) {
            SceneManager.switchPage("/view/LoginView.fxml");
        }
    }

    public void handleSavePart(ActionEvent actionEvent) {
        SparePartsDTO sparePartsDTO = new SparePartsDTO();

        sparePartsDTO.setCode(txtPartId.getText());
        sparePartsDTO.setPartName(txtPartName.getText());
        sparePartsDTO.setCategory(cmbCategory.getValue());
        sparePartsDTO.setCompatibleModel(txtCompatibleModel.getText());
        sparePartsDTO.setQuantity(Integer.parseInt(txtQuantity.getText()));
        sparePartsDTO.setReorderLevel(Integer.parseInt(txtReorderLevel.getText()));
        sparePartsDTO.setUnitPrice(Double.parseDouble(txtUnitPrice.getText()));
        sparePartsDTO.setSupplier(txtSupplier.getText());

        boolean sparePartsDataSaved = service.sparePartsDataSaved(sparePartsDTO);
        if (sparePartsDataSaved){
            AlertUtil.showInfo("Data added Successful", "Do You Want to continue it, " + txtPartName.getText() + "!");
            SceneManager.switchPage("/view/spareParts.fxml");
        }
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

}
