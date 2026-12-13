package DTO;

import java.time.LocalDate;

public class RepairHistoryDTO {
    private String repairId;
    private String customerName;
    private String deviceModel;
    private String technician;
    private String status;
    private LocalDate completedDate;
    private String partsUsed;
    private double totalCost;
    private String paymentSummary;
    private String serviceNotes;

    public RepairHistoryDTO() {
    }

    public RepairHistoryDTO(String repairId, String customerName, String deviceModel,
                            String technician, String status, LocalDate completedDate,
                            String partsUsed, double totalCost, String paymentSummary,
                            String serviceNotes) {
        this.repairId = repairId;
        this.customerName = customerName;
        this.deviceModel = deviceModel;
        this.technician = technician;
        this.status = status;
        this.completedDate = completedDate;
        this.partsUsed = partsUsed;
        this.totalCost = totalCost;
        this.paymentSummary = paymentSummary;
        this.serviceNotes = serviceNotes;
    }

    public String getRepairId() { return repairId; }
    public void setRepairId(String repairId) { this.repairId = repairId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getDeviceModel() { return deviceModel; }
    public void setDeviceModel(String deviceModel) { this.deviceModel = deviceModel; }

    public String getTechnician() { return technician; }
    public void setTechnician(String technician) { this.technician = technician; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getCompletedDate() { return completedDate; }
    public void setCompletedDate(LocalDate completedDate) { this.completedDate = completedDate; }

    public String getPartsUsed() { return partsUsed; }
    public void setPartsUsed(String partsUsed) { this.partsUsed = partsUsed; }

    public double getTotalCost() { return totalCost; }
    public void setTotalCost(double totalCost) { this.totalCost = totalCost; }

    public String getPaymentSummary() { return paymentSummary; }
    public void setPaymentSummary(String paymentSummary) { this.paymentSummary = paymentSummary; }

    public String getServiceNotes() { return serviceNotes; }
    public void setServiceNotes(String serviceNotes) { this.serviceNotes = serviceNotes; }
}