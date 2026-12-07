package DTO;



public class ManageRepairDTO {
    private String repairId;
    private String customerName;
    private String device;
    private String repairStatus;
    private String assignedTechnician;
    private double serviceCharge;
    private String technicianNotes;

    public ManageRepairDTO(String repairId, String customerName, String device, String repairStatus, String assignedTechnician, double serviceCharge, String technicianNotes) {
        this.repairId = repairId;
        this.customerName = customerName;
        this.device = device;
        this.repairStatus = repairStatus;
        this.assignedTechnician = assignedTechnician;
        this.serviceCharge = serviceCharge;
        this.technicianNotes = technicianNotes;
    }

    public ManageRepairDTO() {
    }

    @Override
    public String toString() {
        return "ManageRepairDTO{" +
                "repairId='" + repairId + '\'' +
                ", customerName='" + customerName + '\'' +
                ", device='" + device + '\'' +
                ", repairStatus='" + repairStatus + '\'' +
                ", assignedTechnician='" + assignedTechnician + '\'' +
                ", serviceCharge=" + serviceCharge +
                ", technicianNotes='" + technicianNotes + '\'' +
                '}';
    }

    public String getRepairId() {
        return repairId;
    }

    public void setRepairId(String repairId) {
        this.repairId = repairId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getDevice() {
        return device;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public String getRepairStatus() {
        return repairStatus;
    }

    public void setRepairStatus(String repairStatus) {
        this.repairStatus = repairStatus;
    }

    public String getAssignedTechnician() {
        return assignedTechnician;
    }

    public void setAssignedTechnician(String assignedTechnician) {
        this.assignedTechnician = assignedTechnician;
    }

    public double getserviceCharge() {
        return serviceCharge;
    }

    public void setserviceCharge(double serviceCharge) {
        this.serviceCharge = serviceCharge;
    }

    public String getTechnicianNotes() {
        return technicianNotes;
    }

    public void setTechnicianNotes(String technicianNotes) {
        this.technicianNotes = technicianNotes;
    }


}
