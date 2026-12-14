package controller;

import db.HibernateUtil;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.hibernate.Session;
import org.hibernate.query.Query;
import scene.SceneManager;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class dashboardController {

    // Top Summary KPI Labels
    @FXML public Label lblTotalCustomers;
    @FXML public Label lblActiveRepairs;
    @FXML public Label lblReadyForCollection;
    @FXML public Label lblLowStockCount;
    @FXML public Label lblTodayRevenue;

    // Repair Status Breakdown Labels
    @FXML public Label lblCountReceived;
    @FXML public Label lblCountDiagnosing;
    @FXML public Label lblCountInProgress;
    @FXML public Label lblCountReady;
    @FXML public Label lblCountCollected;
    @FXML public Label lblCountCancelled;

    // Low Stock Spare Parts Table
    @FXML public TableView<LowStockPartRow> tblLowStockParts;
    @FXML public TableColumn<LowStockPartRow, String> colPartName;
    @FXML public TableColumn<LowStockPartRow, Integer> colStockQty;
    @FXML public TableColumn<LowStockPartRow, Integer> colReorderLevel;

    // Recent Repairs Table
    @FXML public TableView<RecentRepairRow> tblRecentRepairs;
    @FXML public TableColumn<RecentRepairRow, String> colRepairId;
    @FXML public TableColumn<RecentRepairRow, String> colCustomer;
    @FXML public TableColumn<RecentRepairRow, String> colDevice;
    @FXML public TableColumn<RecentRepairRow, String> colTechnician;
    @FXML public TableColumn<RecentRepairRow, LocalDate> colReceivedDate;
    @FXML public TableColumn<RecentRepairRow, String> colStatus;

    // Tab navigation වලදී data instant පෙන්නන්න persistent lists & snapshot state
    private static final ObservableList<LowStockPartRow> persistentLowStockRows = FXCollections.observableArrayList();
    private static final ObservableList<RecentRepairRow> persistentRecentRepairRows = FXCollections.observableArrayList();
    private static DashboardSnapshot lastSnapshot = new DashboardSnapshot();

    @FXML
    public void initialize() {
        setupTableColumns();
        tblLowStockParts.setItems(persistentLowStockRows);
        tblRecentRepairs.setItems(persistentRecentRepairRows);

        // කලින් load වුණු counts / rows තියෙනවා නම් වහාම UI එකේ පෙන්නනවා
        applySnapshotToLabels(lastSnapshot);

        // Scene / SessionFactory සූදානම් වුණාට පස්සේ DB එකෙන් fresh counts & tables load කරනවා
        Platform.runLater(this::loadDashboardData);
    }

    private void setupTableColumns() {
        if (colPartName != null) {
            colPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        }
        if (colStockQty != null) {
            colStockQty.setCellValueFactory(new PropertyValueFactory<>("stockQty"));
        }
        if (colReorderLevel != null) {
            colReorderLevel.setCellValueFactory(new PropertyValueFactory<>("reorderLevel"));
        }

        if (colRepairId != null) {
            colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        }
        if (colCustomer != null) {
            colCustomer.setCellValueFactory(new PropertyValueFactory<>("customer"));
        }
        if (colDevice != null) {
            colDevice.setCellValueFactory(new PropertyValueFactory<>("device"));
        }
        if (colTechnician != null) {
            colTechnician.setCellValueFactory(new PropertyValueFactory<>("technician"));
        }
        if (colReceivedDate != null) {
            colReceivedDate.setCellValueFactory(new PropertyValueFactory<>("receivedDate"));
        }
        if (colStatus != null) {
            colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        }
    }

    public void loadDashboardData() {
        DashboardSnapshot snapshot = new DashboardSnapshot();
        List<LowStockPartRow> lowStockList = new ArrayList<>();
        List<RecentRepairRow> recentRepairList = new ArrayList<>();

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // 1. Total Customers Count
            Long totalCustomers = fetchLongCount(session, "SELECT COUNT(*) FROM CustomerEntity");
            snapshot.totalCustomers = totalCustomers != null ? totalCustomers : 0L;

            // 2. Repair History / Status Counts
            long received = countHistoryByStatus(session, "Received");
            long diagnosing = countHistoryByStatus(session, "Diagnosing");
            long inProgress = countHistoryByStatus(session, "In Progress");
            long ready = countHistoryByStatus(session, "Completed");
            long collected = countHistoryByStatus(session, "Delivered");
            long cancelled = countHistoryByStatus(session, "Cancelled");

            // "Ready" status එක වෙනම තියෙනවා නම් එකතු කරනවා
            long readyAlt = countHistoryByStatus(session, "Ready");
            snapshot.countReceived = received;
            snapshot.countDiagnosing = diagnosing;
            snapshot.countInProgress = inProgress;
            snapshot.countReady = ready + readyAlt;
            snapshot.countCollected = collected;
            snapshot.countCancelled = cancelled;
            snapshot.activeRepairs = diagnosing + inProgress;
            snapshot.readyForCollection = ready + readyAlt;

            // 3. Today's / Total Collected Revenue (InvoiceEntity)
            Double paidSum = fetchDoubleSum(session, "SELECT COALESCE(SUM(i.paidAmount), 0.0) FROM InvoiceEntity i");
            snapshot.todayRevenue = paidSum != null ? paidSum : 0.0;

            // 4. Low Stock Spare Parts (quantity <= reorderLevel)
            Query<Object[]> lowStockQuery = session.createQuery(
                    "SELECT s.partName, s.quantity, s.reorderLevel FROM SparePartsEntity s WHERE s.quantity <= s.reorderLevel ORDER BY s.quantity ASC",
                    Object[].class
            );
            for (Object[] row : lowStockQuery.list()) {
                String partName = row[0] != null ? String.valueOf(row[0]) : "";
                int qty = row[1] instanceof Number ? ((Number) row[1]).intValue() : 0;
                int reorder = row[2] instanceof Number ? ((Number) row[2]).intValue() : 0;
                lowStockList.add(new LowStockPartRow(partName, qty, reorder));
            }
            snapshot.lowStockCount = lowStockList.size();

            // 5. Recent Repairs (RepairHistoryEntity)
            Query<Object[]> recentQuery = session.createQuery(
                    "SELECT r.repairId, r.customerName, r.deviceModel, r.technician, r.completedDate, r.status FROM RepairHistoryEntity r ORDER BY r.completedDate DESC, r.repairId DESC",
                    Object[].class
            );
            recentQuery.setMaxResults(10);
            for (Object[] row : recentQuery.list()) {
                String repairId = row[0] != null ? String.valueOf(row[0]) : "";
                String customer = row[1] != null ? String.valueOf(row[1]) : "";
                String device = row[2] != null ? String.valueOf(row[2]) : "";
                String technician = row[3] != null ? String.valueOf(row[3]) : "";
                LocalDate date = row[4] instanceof LocalDate ? (LocalDate) row[4] : null;
                String status = row[5] != null ? String.valueOf(row[5]) : "";
                recentRepairList.add(new RecentRepairRow(repairId, customer, device, technician, date, status));
            }

            lastSnapshot = snapshot;
            persistentLowStockRows.setAll(lowStockList);
            persistentRecentRepairRows.setAll(recentRepairList);

        } catch (Exception e) {
            System.err.println("Error loading dashboard data: " + e.getMessage());
            e.printStackTrace();
        }

        applySnapshotToLabels(lastSnapshot);
        if (tblLowStockParts != null) {
            if (tblLowStockParts.getItems() != persistentLowStockRows) {
                tblLowStockParts.setItems(persistentLowStockRows);
            }
            tblLowStockParts.refresh();
        }
        if (tblRecentRepairs != null) {
            if (tblRecentRepairs.getItems() != persistentRecentRepairRows) {
                tblRecentRepairs.setItems(persistentRecentRepairRows);
            }
            tblRecentRepairs.refresh();
        }
    }

    private long countHistoryByStatus(Session session, String status) {
        try {
            Query<Long> q = session.createQuery(
                    "SELECT COUNT(*) FROM RepairHistoryEntity r WHERE LOWER(r.status) = LOWER(:status)",
                    Long.class
            );
            q.setParameter("status", status);
            Long res = q.uniqueResult();
            return res != null ? res : 0L;
        } catch (Exception e) {
            return 0L;
        }
    }

    private Long fetchLongCount(Session session, String hql) {
        try {
            Query<Long> q = session.createQuery(hql, Long.class);
            return q.uniqueResult();
        } catch (Exception e) {
            return 0L;
        }
    }

    private Double fetchDoubleSum(Session session, String hql) {
        try {
            Query<Double> q = session.createQuery(hql, Double.class);
            return q.uniqueResult();
        } catch (Exception e) {
            return 0.0;
        }
    }

    private void applySnapshotToLabels(DashboardSnapshot s) {
        if (s == null) return;
        if (lblTotalCustomers != null) lblTotalCustomers.setText(String.valueOf(s.totalCustomers));
        if (lblActiveRepairs != null) lblActiveRepairs.setText(String.valueOf(s.activeRepairs));
        if (lblReadyForCollection != null) lblReadyForCollection.setText(String.valueOf(s.readyForCollection));
        if (lblLowStockCount != null) lblLowStockCount.setText(String.valueOf(s.lowStockCount));
        if (lblTodayRevenue != null) lblTodayRevenue.setText(String.format("LKR %.2f", s.todayRevenue));

        if (lblCountReceived != null) lblCountReceived.setText(String.valueOf(s.countReceived));
        if (lblCountDiagnosing != null) lblCountDiagnosing.setText(String.valueOf(s.countDiagnosing));
        if (lblCountInProgress != null) lblCountInProgress.setText(String.valueOf(s.countInProgress));
        if (lblCountReady != null) lblCountReady.setText(String.valueOf(s.countReady));
        if (lblCountCollected != null) lblCountCollected.setText(String.valueOf(s.countCollected));
        if (lblCountCancelled != null) lblCountCancelled.setText(String.valueOf(s.countCancelled));
    }

    // ==================== Navigation & Action Handlers ====================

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
        SceneManager.switchPage("/view/reportAndAnalytics.fxml");
    }

    public void handleLogoutOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/LoginView.fxml");
    }

    public void handleTableNavRepairsOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/deviceIntakeView.fxml");
    }

    public void handleRefreshOnAction(ActionEvent actionEvent) {
        loadDashboardData();
    }

    // ==================== Row & Snapshot Helper Classes ====================

    public static class LowStockPartRow {
        private final String partName;
        private final int stockQty;
        private final int reorderLevel;

        public LowStockPartRow(String partName, int stockQty, int reorderLevel) {
            this.partName = partName;
            this.stockQty = stockQty;
            this.reorderLevel = reorderLevel;
        }

        public String getPartName() { return partName; }
        public int getStockQty() { return stockQty; }
        public int getReorderLevel() { return reorderLevel; }
    }

    public static class RecentRepairRow {
        private final String repairId;
        private final String customer;
        private final String device;
        private final String technician;
        private final LocalDate receivedDate;
        private final String status;

        public RecentRepairRow(String repairId, String customer, String device,
                               String technician, LocalDate receivedDate, String status) {
            this.repairId = repairId;
            this.customer = customer;
            this.device = device;
            this.technician = technician;
            this.receivedDate = receivedDate;
            this.status = status;
        }

        public String getRepairId() { return repairId; }
        public String getCustomer() { return customer; }
        public String getDevice() { return device; }
        public String getTechnician() { return technician; }
        public LocalDate getReceivedDate() { return receivedDate; }
        public String getStatus() { return status; }
    }

    private static class DashboardSnapshot {
        long totalCustomers = 0L;
        long activeRepairs = 0L;
        long readyForCollection = 0L;
        long lowStockCount = 0L;
        double todayRevenue = 0.0;

        long countReceived = 0L;
        long countDiagnosing = 0L;
        long countInProgress = 0L;
        long countReady = 0L;
        long countCollected = 0L;
        long countCancelled = 0L;
    }
}