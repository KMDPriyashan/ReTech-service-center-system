package entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "report_snapshots")
public class ReportSnapshotEntity {

    @Id
    @Column(name = "report_id", length = 30)
    private String reportId;

    @Column(name = "report_type", nullable = false, length = 60)
    private String reportType;

    @Column(name = "reference_id", nullable = false, length = 30)
    private String referenceId;

    @Column(name = "record_date")
    private LocalDate recordDate;

    @Column(name = "category_or_customer", length = 150)
    private String categoryOrCustomer;

    @Column(name = "description", length = 300)
    private String description;

    @Column(name = "status", length = 40)
    private String status;

    @Column(name = "amount", nullable = false)
    private double amount;

    @Column(name = "collected_amount", nullable = false)
    private double collectedAmount;

    @Column(name = "pending_amount", nullable = false)
    private double pendingAmount;

    public ReportSnapshotEntity() {
    }

    public ReportSnapshotEntity(String reportId, String reportType, String referenceId,
                                LocalDate recordDate, String categoryOrCustomer,
                                String description, String status, double amount,
                                double collectedAmount, double pendingAmount) {
        this.reportId = reportId;
        this.reportType = reportType;
        this.referenceId = referenceId;
        this.recordDate = recordDate;
        this.categoryOrCustomer = categoryOrCustomer;
        this.description = description;
        this.status = status;
        this.amount = amount;
        this.collectedAmount = collectedAmount;
        this.pendingAmount = pendingAmount;
    }

    public String getReportId() { return reportId; }
    public void setReportId(String reportId) { this.reportId = reportId; }

    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }

    public String getReferenceId() { return referenceId; }
    public void setReferenceId(String referenceId) { this.referenceId = referenceId; }

    public LocalDate getRecordDate() { return recordDate; }
    public void setRecordDate(LocalDate recordDate) { this.recordDate = recordDate; }

    public String getCategoryOrCustomer() { return categoryOrCustomer; }
    public void setCategoryOrCustomer(String categoryOrCustomer) { this.categoryOrCustomer = categoryOrCustomer; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public double getCollectedAmount() { return collectedAmount; }
    public void setCollectedAmount(double collectedAmount) { this.collectedAmount = collectedAmount; }

    public double getPendingAmount() { return pendingAmount; }
    public void setPendingAmount(double pendingAmount) { this.pendingAmount = pendingAmount; }
}