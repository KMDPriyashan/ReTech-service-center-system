package entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "repair_history")
public class RepairHistoryEntity {

    @Id
    @Column(name = "repair_id", length = 25)
    private String repairId;

    @Column(name = "customer_name", nullable = false, length = 120)
    private String customerName;

    @Column(name = "device_model", nullable = false, length = 150)
    private String deviceModel;

    @Column(name = "technician", length = 100)
    private String technician;

    @Column(name = "status", length = 40)
    private String status;

    @Column(name = "completed_date")
    private LocalDate completedDate;

    @Column(name = "parts_used", length = 300)
    private String partsUsed;

    @Column(name = "total_cost", nullable = false)
    private double totalCost;

    @Column(name = "payment_summary", length = 120)
    private String paymentSummary;

    @Column(name = "service_notes", length = 500)
    private String serviceNotes;

    public RepairHistoryEntity() {
    }

    public RepairHistoryEntity(String repairId, String customerName, String deviceModel,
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