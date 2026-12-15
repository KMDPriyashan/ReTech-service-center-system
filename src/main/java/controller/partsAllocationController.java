package controller;

import DTO.ManageRepairDTO;
import DTO.PartAllocationDTO;
import DTO.RepairDTO;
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
import service.RepairService;
import service.SparePartsService;
import service.impl.RepairServiceimpl;
import service.impl.SparePartsServiceimpl;
import service.impl.partAllocatedServiceimpl;
import service.partAllocatedService;
import util.AlertUtil;

import java.util.List;

public class partsAllocationController {

    public TextField txtSearch;
    public TableView tblAllocations;
    public TableColumn colAllocationId;
    public TableColumn colRepairId;
    public TableColumn colPartName;
    public TableColumn colTechnician;
    public TableColumn colQty;
    public TableColumn colUnitPrice;
    public TableColumn colTotalPrice;

    private FilteredList<ManageRepairDTO> filteredRepairId;

    RepairService repairService = new RepairServiceimpl();
    SparePartsService sparePartsService = new SparePartsServiceimpl();
    partAllocatedService service = new partAllocatedServiceimpl();

    private final ObservableList<PartAllocationDTO> masterPartsAllocatedList = FXCollections.observableArrayList();
    private FilteredList<PartAllocationDTO> filteredAllocations;

    public TextField txtAllocationId;
    public ComboBox cmbRepairId;
    public TextField txtRepairSummary;
    public ComboBox cmbSparePart;
    public TextField txtAvailableStock;
    public TextField txtUnitPrice;
    public TextField txtAllocateQty;
    public TextField txtLineTotal;
    public TextArea txtNotes;
    public ComboBox cmbFilterRepair;

    @FXML
    public void initialize() {
        setupComboBoxes();
        setupTableColumns();
        loadAllPartAllocation();
    }

    private void setupComboBoxes() {
        ObservableList<String> repairIds = FXCollections.observableArrayList();
        List<String> repairIdList = repairService.getRepairId();
        for (String repair : repairIdList) {
            if (repair != null) {
                repairIds.add(repair);
            }
        }
        cmbRepairId.setItems(repairIds);

        ObservableList<String> spareParts = FXCollections.observableArrayList();
        List<String> allPartsName = sparePartsService.getAllPartsName();
        for (String parts : allPartsName) {
            if (parts != null) {
                spareParts.add(parts);
            }
        }
        cmbSparePart.setItems(spareParts);

        ObservableList<String> filterRepairs = FXCollections.observableArrayList("All Repairs");
        filterRepairs.addAll(repairIds);
        cmbFilterRepair.setItems(filterRepairs);
        cmbFilterRepair.setValue("All Repairs");

    }

    public void setupTableColumns() {
        colAllocationId.setCellValueFactory(new PropertyValueFactory<>("allocationId"));
        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        colTechnician.setCellValueFactory(new PropertyValueFactory<>("deviceAndCustomer"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("allocatedQty"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colTotalPrice.setCellValueFactory(new PropertyValueFactory<>("lineTotal"));
    }

    private void loadAllPartAllocation() {
        List<PartAllocationDTO> partAllocationDTOS = service.getAllPartsAllocation();
        masterPartsAllocatedList.setAll(partAllocationDTOS != null ? partAllocationDTOS : FXCollections.emptyObservableList());

        filteredAllocations = new FilteredList<>(masterPartsAllocatedList, allocation -> true);
        tblAllocations.setItems(filteredAllocations);
    }

    public void handleTableSelect(MouseEvent mouseEvent) {
        PartAllocationDTO selected = (PartAllocationDTO) tblAllocations.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtAllocationId.setText(selected.getAllocationId());
            cmbRepairId.setValue(selected.getRepairId());
            txtRepairSummary.setText(selected.getDeviceAndCustomer());
            cmbSparePart.setValue(selected.getPartName());
            txtAvailableStock.setText(String.valueOf(selected.getStock()));
            txtUnitPrice.setText(String.valueOf(selected.getUnitPrice()));
            txtAllocateQty.setText(selected.getAllocatedQty());
            txtLineTotal.setText(String.valueOf(selected.getLineTotal()));
            txtNotes.setText(selected.getAllocateNote());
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
    public void handleQtyChange(KeyEvent keyEvent) {
    }

    public void handleAllocatePart(ActionEvent actionEvent) {
        PartAllocationDTO partAllocationDTO = new PartAllocationDTO();

        partAllocationDTO.setAllocationId(txtAllocationId.getText());
        partAllocationDTO.setRepairId(cmbRepairId.getValue().toString());
        partAllocationDTO.setDeviceAndCustomer(txtRepairSummary.getText());
        partAllocationDTO.setPartName(cmbSparePart.getValue().toString());
        partAllocationDTO.setStock(Integer.parseInt(txtAvailableStock.getText()));
        partAllocationDTO.setUnitPrice(Double.parseDouble(txtUnitPrice.getText()));
        partAllocationDTO.setAllocatedQty(txtAllocateQty.getText());
        partAllocationDTO.setLineTotal(Double.parseDouble(txtLineTotal.getText()));
        partAllocationDTO.setAllocateNote(txtNotes.getText());

        boolean allocatedPartsDataSaved = service.allocatedPartsDataSaved(partAllocationDTO);
        if (allocatedPartsDataSaved){
            AlertUtil.showInfo("Allocated part added Successful", "Do You Want to continue it, " + txtAllocationId.getText() + "!");
            SceneManager.switchPage("/view/partsAllocationView.fxml.fxml");
        }
    }

    public void handleUpdateAllocation(ActionEvent actionEvent) {

    }

    public void handleClearForm(ActionEvent actionEvent) {
        txtAllocationId.clear();

        cmbRepairId.getSelectionModel().clearSelection();
        cmbRepairId.setValue(null);

        txtRepairSummary.clear();

        cmbSparePart.getSelectionModel().clearSelection();
        cmbSparePart.setValue(null);

        txtAvailableStock.clear();
        txtUnitPrice.clear();
        txtAllocateQty.clear();
        txtLineTotal.clear();
        txtNotes.clear();
        txtAllocationId.requestFocus();
    }

    private void applyFilters() {
        if (filteredRepairId == null) {
            return;
        }

        String selectedCategory = cmbFilterRepair.getValue().toString();
        String keyword = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();

        filteredRepairId.setPredicate(part -> {
            if (part == null) {
                return false;
            }

            boolean matchCategory = selectedCategory == null
                    || selectedCategory.isBlank()
                    || "All Categories".equalsIgnoreCase(selectedCategory)
                    || (part.getCustomerName() != null && part.getCustomerName().equalsIgnoreCase(selectedCategory));

            boolean matchKeyword = keyword.isEmpty()
                    || (part.getDevice() != null && part.getDevice().toLowerCase().contains(keyword))
                    || (part.getRepairStatus() != null && part.getRepairStatus().toLowerCase().contains(keyword));

            return matchCategory && matchKeyword;
        });
    }

    public void handleRemoveAllocation(ActionEvent actionEvent) {
        boolean allocationDeleted = service.deleteAllocation(txtAllocationId.getText());
        if (allocationDeleted){
            AlertUtil.showInfo("Parts allocation deleted Successful", "Do You Want to continue it, " + txtAllocationId.getText() + "!");
            SceneManager.switchPage("/view/spareParts.fxml");
        }
    }

    public void handleFilterAllocations(ActionEvent actionEvent) {
        applyFilters();
    }

    public void handleSearchAllocations(KeyEvent keyEvent) {
        applyFilters();
    }

    public void handleResetFilter(ActionEvent actionEvent) {
        cmbFilterRepair.setValue("All Categories");
        txtSearch.clear();

        if (filteredRepairId != null) {
            filteredRepairId.setPredicate(part -> true);
        }

        tblAllocations.getSelectionModel().clearSelection();
    }

}
