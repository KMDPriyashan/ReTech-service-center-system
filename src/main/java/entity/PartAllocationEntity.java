package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "part_allocation")
public class PartAllocationEntity {

    @Id
    private Integer id;
    private String allocationId;
    private String repairId;
    private String deviceAndCustomer;
    private String partName;
    private int stock;
    private double unitPrice;
    private String allocatedQty;
    private double lineTotal;
    private String allocateNote;

    public PartAllocationEntity() {
    }

    public PartAllocationEntity(String allocationId, String repairId, String deviceAndCustomer, String partName, int stock, double unitPrice, String allocatedQty, double lineTotal, String allocateNote) {
        this.allocationId = allocationId;
        this.repairId = repairId;
        this.deviceAndCustomer = deviceAndCustomer;
        this.partName = partName;
        this.stock = stock;
        this.unitPrice = unitPrice;
        this.allocatedQty = allocatedQty;
        this.lineTotal = lineTotal;
        this.allocateNote = allocateNote;
    }

    @Override
    public String toString() {
        return "PartAllocationEntity{" +
                "allocationId='" + allocationId + '\'' +
                ", repairId='" + repairId + '\'' +
                ", deviceAndCustomer='" + deviceAndCustomer + '\'' +
                ", partName='" + partName + '\'' +
                ", stock=" + stock +
                ", unitPrice=" + unitPrice +
                ", allocatedQty='" + allocatedQty + '\'' +
                ", lineTotal=" + lineTotal +
                ", allocateNote='" + allocateNote + '\'' +
                '}';
    }

    public String getAllocationId() {
        return allocationId;
    }

    public void setAllocationId(String allocationId) {
        this.allocationId = allocationId;
    }

    public String getRepairId() {
        return repairId;
    }

    public void setRepairId(String repairId) {
        this.repairId = repairId;
    }

    public String getDeviceAndCustomer() {
        return deviceAndCustomer;
    }

    public void setDeviceAndCustomer(String deviceAndCustomer) {
        this.deviceAndCustomer = deviceAndCustomer;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getAllocatedQty() {
        return allocatedQty;
    }

    public void setAllocatedQty(String allocatedQty) {
        this.allocatedQty = allocatedQty;
    }

    public double getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(double lineTotal) {
        this.lineTotal = lineTotal;
    }

    public String getAllocateNote() {
        return allocateNote;
    }

    public void setAllocateNote(String allocateNote) {
        this.allocateNote = allocateNote;
    }
}
