package controller;

import DTO.ReportBreakdownDTO;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;
import scene.SceneManager;
import service.ReportService;
import service.impl.ReportServiceImpl;
import util.AlertUtil;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class reportAndAnalyticsController {

    // Filter & Report Controls
    @FXML public ComboBox<String> cmbReportType;
    @FXML public DatePicker dpFromDate;
    @FXML public DatePicker dpToDate;
    @FXML public ComboBox<String> cmbFilterStatus;

    // Save Snapshot Form Controls
    @FXML public TextField txtReportId;
    @FXML public TextField txtReferenceId;
    @FXML public TextField txtCategoryOrCustomer;
    @FXML public TextField txtDescription;
    @FXML public DatePicker dpRecordDate;
    @FXML public ComboBox<String> cmbSnapshotStatus;
    @FXML public TextField txtAmount;
    @FXML public TextField txtCollectedAmount;

    // Action Buttons
    @FXML public Button btnGenerateReport;
    @FXML public Button btnResetReport;
    @FXML public Button btnExportCsv;
    @FXML public Button btnSaveSnapshot;
    @FXML public Button btnClearSnapshotForm;

    // Summary KPI Labels
    @FXML public Label lblTotalRevenue;
    @FXML public Label lblCollectedAmount;
    @FXML public Label lblPendingBalance;
    @FXML public Label lblTotalCount;

    // Report Breakdown Table Controls
    @FXML public Label lblReportTitle;
    @FXML public Label lblRowCount;
    @FXML public TableView<ReportBreakdownDTO> tblReportBreakdown;
    @FXML public TableColumn<ReportBreakdownDTO, String> colReferenceId;
    @FXML public TableColumn<ReportBreakdownDTO, LocalDate> colDate;
    @FXML public TableColumn<ReportBreakdownDTO, String> colCategoryOrCustomer;
    @FXML public TableColumn<ReportBreakdownDTO, String> colDescription;
    @FXML public TableColumn<ReportBreakdownDTO, String> colStatus;
    @FXML public TableColumn<ReportBreakdownDTO, Double> colAmount;

    private final ReportService reportService = new ReportServiceImpl();

    // Tab switch කරනකොට data නැති නොවී තියාගන්න persistent ObservableList
    private static final ObservableList<ReportBreakdownDTO> persistentReportRows = FXCollections.observableArrayList();
    private static String lastSelectedReportType = "Saved Snapshots";
    private static String lastSelectedStatus = "All";

    @FXML
    public void initialize() {
        setupComboBoxes();
        setupTableColumns();

        // Persistent list එක TableView එකට attach කරනවා
        tblReportBreakdown.setItems(persistentReportRows);

        if (dpRecordDate != null && dpRecordDate.getValue() == null) {
            dpRecordDate.setValue(LocalDate.now());
        }

        // කලින් load වුණු rows තියෙනවා නම් ඒවා immediately පෙන්නනවා
        updateKpisAndCounts(persistentReportRows);
        if (lblReportTitle != null) {
            lblReportTitle.setText(cmbReportType.getValue() + " - Breakdown");
        }

        // Scene / Hibernate ready වුණාට පස්සේ DB එකෙන් fresh data load කරනවා
        Platform.runLater(this::generateCurrentReport);
    }

    private void setupComboBoxes() {
        ObservableList<String> reportTypes = FXCollections.observableArrayList(
                "Saved Snapshots",
                "Revenue & Payment Summary",
                "Repair History Summary",
                "Spare Parts Usage"
        );
        cmbReportType.setItems(reportTypes);
        cmbReportType.setValue(lastSelectedReportType != null ? lastSelectedReportType : "Saved Snapshots");

        ObservableList<String> statuses = FXCollections.observableArrayList(
                "All",
                "Paid",
                "Partially Paid",
                "Pending",
                "Completed",
                "Delivered",
                "Allocated"
        );
        cmbFilterStatus.setItems(statuses);
        cmbFilterStatus.setValue(lastSelectedStatus != null ? lastSelectedStatus : "All");

        if (cmbSnapshotStatus != null) {
            ObservableList<String> snapshotStatuses = FXCollections.observableArrayList(
                    "Paid",
                    "Partially Paid",
                    "Pending",
                    "Completed"
            );
            cmbSnapshotStatus.setItems(snapshotStatuses);
            cmbSnapshotStatus.setValue("Paid");
        }
    }

    private void setupTableColumns() {
        colReferenceId.setCellValueFactory(new PropertyValueFactory<>("referenceId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("recordDate"));
        colCategoryOrCustomer.setCellValueFactory(new PropertyValueFactory<>("categoryOrCustomer"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
    }

    public void handleGenerateReport(ActionEvent actionEvent) {
        generateCurrentReport();
    }

    public void handleResetReport(ActionEvent actionEvent) {
        cmbReportType.setValue("Saved Snapshots");
        dpFromDate.setValue(null);
        dpToDate.setValue(null);
        cmbFilterStatus.setValue("All");
        lastSelectedReportType = "Saved Snapshots";
        lastSelectedStatus = "All";
        generateCurrentReport();
    }

    public void handleSaveSnapshot(ActionEvent actionEvent) {
        String reportId = txtReportId.getText() == null ? "" : txtReportId.getText().trim();
        String referenceId = txtReferenceId.getText() == null ? "" : txtReferenceId.getText().trim();
        String categoryOrCustomer = txtCategoryOrCustomer.getText() == null ? "" : txtCategoryOrCustomer.getText().trim();
        String description = txtDescription.getText() == null ? "" : txtDescription.getText().trim();
        LocalDate recordDate = (dpRecordDate != null && dpRecordDate.getValue() != null)
                ? dpRecordDate.getValue()
                : LocalDate.now();
        String status = (cmbSnapshotStatus != null && cmbSnapshotStatus.getValue() != null)
                ? cmbSnapshotStatus.getValue()
                : "Paid";

        if (reportId.isEmpty() || referenceId.isEmpty() || categoryOrCustomer.isEmpty()) {
            AlertUtil.showWarning("Validation", "Please fill Snapshot ID, Reference ID, and Customer / Category.");
            return;
        }

        double amount = parseDoubleOrZero(txtAmount != null ? txtAmount.getText() : "0");
        double collected = parseDoubleOrZero(txtCollectedAmount != null ? txtCollectedAmount.getText() : "0");
        double pending = Math.max(0.0, amount - collected);

        ReportBreakdownDTO snapshotDTO = new ReportBreakdownDTO(
                reportId,
                "Saved Snapshots",
                referenceId,
                recordDate,
                categoryOrCustomer,
                description,
                status,
                amount,
                collected,
                pending
        );

        if (reportService.saveReportSnapshot(snapshotDTO)) {
            AlertUtil.showInfo("Saved", "Report snapshot " + reportId + " saved to database.");
            handleClearSnapshotForm(null);
            cmbReportType.setValue("Saved Snapshots");
            cmbFilterStatus.setValue("All");
            lastSelectedReportType = "Saved Snapshots";
            lastSelectedStatus = "All";
            generateCurrentReport();
        } else {
            AlertUtil.showError("Error", "Failed to save report snapshot. Check duplicate ID or DB connection.");
        }
    }

    public void handleClearSnapshotForm(ActionEvent actionEvent) {
        if (txtReportId != null) txtReportId.clear();
        if (txtReferenceId != null) txtReferenceId.clear();
        if (txtCategoryOrCustomer != null) txtCategoryOrCustomer.clear();
        if (txtDescription != null) txtDescription.clear();
        if (dpRecordDate != null) dpRecordDate.setValue(LocalDate.now());
        if (cmbSnapshotStatus != null) cmbSnapshotStatus.setValue("Paid");
        if (txtAmount != null) txtAmount.clear();
        if (txtCollectedAmount != null) txtCollectedAmount.clear();
    }

    private double parseDoubleOrZero(String value) {
        if (value == null || value.trim().isEmpty()) {
            return 0.0;
        }
        try {
            return Math.max(0.0, Double.parseDouble(value.trim()));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private void generateCurrentReport() {
        try {
            String reportType = cmbReportType.getValue() != null ? cmbReportType.getValue() : "Saved Snapshots";
            LocalDate fromDate = dpFromDate.getValue();
            LocalDate toDate = dpToDate.getValue();
            String status = cmbFilterStatus.getValue() != null ? cmbFilterStatus.getValue() : "All";

            lastSelectedReportType = reportType;
            lastSelectedStatus = status;

            List<ReportBreakdownDTO> generated = reportService.generateReport(reportType, fromDate, toDate, status);

            if (generated != null) {
                persistentReportRows.setAll(generated);
            } else {
                persistentReportRows.clear();
            }

            if (tblReportBreakdown.getItems() != persistentReportRows) {
                tblReportBreakdown.setItems(persistentReportRows);
            }
            tblReportBreakdown.refresh();

            if (lblReportTitle != null) {
                lblReportTitle.setText(reportType + " - Breakdown");
            }
            updateKpisAndCounts(persistentReportRows);
        } catch (Exception e) {
            System.err.println("Error generating report in controller: " + e.getMessage());
            e.printStackTrace();
            updateKpisAndCounts(persistentReportRows);
        }
    }

    private void updateKpisAndCounts(List<ReportBreakdownDTO> rows) {
        double totalRevenue = reportService.calculateTotalRevenue(rows);
        double collected = reportService.calculateCollectedPayments(rows);
        double pending = reportService.calculatePendingBalance(rows);
        int count = rows != null ? rows.size() : 0;

        if (lblTotalRevenue != null) lblTotalRevenue.setText(String.format("%.2f", totalRevenue));
        if (lblCollectedAmount != null) lblCollectedAmount.setText(String.format("%.2f", collected));
        if (lblPendingBalance != null) lblPendingBalance.setText(String.format("%.2f", pending));
        if (lblTotalCount != null) lblTotalCount.setText(String.valueOf(count));
        if (lblRowCount != null) lblRowCount.setText(count + (count == 1 ? " Row" : " Rows"));
    }

    public void handleExportCsv(ActionEvent actionEvent) {
        if (persistentReportRows.isEmpty()) {
            AlertUtil.showWarning("Empty Report", "There are no report rows to export.");
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Export Report as CSV");
        fileChooser.setInitialFileName("retech-report.csv");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files (*.csv)", "*.csv"));

        File file = fileChooser.showSaveDialog(tblReportBreakdown.getScene().getWindow());
        if (file == null) {
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, StandardCharsets.UTF_8))) {
            writer.write("Reference ID,Date,Customer / Category,Details,Status,Amount (LKR)");
            writer.newLine();

            for (ReportBreakdownDTO row : persistentReportRows) {
                String line = String.join(",",
                        escapeCsv(row.getReferenceId()),
                        escapeCsv(Objects.toString(row.getRecordDate(), "")),
                        escapeCsv(row.getCategoryOrCustomer()),
                        escapeCsv(row.getDescription()),
                        escapeCsv(row.getStatus()),
                        String.format("%.2f", row.getAmount())
                );
                writer.write(line);
                writer.newLine();
            }

            AlertUtil.showInfo("Exported", "Report exported successfully to:\n" + file.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.showError("Export Failed", "Could not export CSV file: " + e.getMessage());
        }
    }

    private String escapeCsv(String value) {
        String safe = value == null ? "" : value.replace("\"", "\"\"");
        return "\"" + safe + "\"";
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
        SceneManager.switchPage("/view/reportAndAnalyticsView.fxml");
    }

    public void handleLogout(ActionEvent actionEvent) {
        if (AlertUtil.showConfirmation("Logout", "Are you sure you want to logout?")) {
            SceneManager.switchPage("/view/LoginView.fxml");
        }
    }
}