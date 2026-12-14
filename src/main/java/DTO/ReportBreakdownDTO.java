package DTO;

import java.time.LocalDate;

public class ReportBreakdownDTO {
    private String reportId;
    private String reportType;
    private String referenceId;
    private LocalDate recordDate;
    private String categoryOrCustomer;
    private String description;
    private String status;
    private double amount;
    private double collectedAmount;
    private double pendingAmount;

    public ReportBreakdownDTO() {
    }

    public ReportBreakdownDTO(String reportId, String reportType, String referenceId,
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