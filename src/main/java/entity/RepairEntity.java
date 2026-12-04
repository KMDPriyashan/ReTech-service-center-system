package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "repair")
public class RepairEntity {

    @Id
    private String repairId;
    private String customerId;
    private String deviceType;
    private String brand;
    private String model;
    private String serialNumber;
    private LocalDate receivedDate;
    private LocalDate estimatedCompletionDate;
    private String assignedTechnician;
    private double ServiceCharge;
    private String technicianNotes;

    public RepairEntity() {
    }

    public RepairEntity(String repairId, String customerId, String deviceType, String brand, String model, String serialNumber, LocalDate receivedDate, LocalDate estimatedCompletionDate, String assignedTechnician, double serviceCharge, String technicianNotes) {
        this.repairId = repairId;
        this.customerId = customerId;
        this.deviceType = deviceType;
        this.brand = brand;
        this.model = model;
        this.serialNumber = serialNumber;
        this.receivedDate = receivedDate;
        this.estimatedCompletionDate = estimatedCompletionDate;
        this.assignedTechnician = assignedTechnician;
        ServiceCharge = serviceCharge;
        this.technicianNotes = technicianNotes;
    }

    @Override
    public String toString() {
        return "RepairEntity{" +
                "repairId='" + repairId + '\'' +
                ", customerId='" + customerId + '\'' +
                ", deviceType='" + deviceType + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", serialNumber='" + serialNumber + '\'' +
                ", receivedDate=" + receivedDate +
                ", estimatedCompletionDate=" + estimatedCompletionDate +
                ", assignedTechnician='" + assignedTechnician + '\'' +
                ", ServiceCharge=" + ServiceCharge +
                ", technicianNotes='" + technicianNotes + '\'' +
                '}';
    }

    public String getRepairId() {
        return repairId;
    }

    public void setRepairId(String repairId) {
        this.repairId = repairId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public LocalDate getReceivedDate() {
        return receivedDate;
    }

    public void setReceivedDate(LocalDate receivedDate) {
        this.receivedDate = receivedDate;
    }

    public LocalDate getEstimatedCompletionDate() {
        return estimatedCompletionDate;
    }

    public void setEstimatedCompletionDate(LocalDate estimatedCompletionDate) {
        this.estimatedCompletionDate = estimatedCompletionDate;
    }

    public String getAssignedTechnician() {
        return assignedTechnician;
    }

    public void setAssignedTechnician(String assignedTechnician) {
        this.assignedTechnician = assignedTechnician;
    }

    public double getServiceCharge() {
        return ServiceCharge;
    }

    public void setServiceCharge(double serviceCharge) {
        ServiceCharge = serviceCharge;
    }

    public String getTechnicianNotes() {
        return technicianNotes;
    }

    public void setTechnicianNotes(String technicianNotes) {
        this.technicianNotes = technicianNotes;
    }
}
