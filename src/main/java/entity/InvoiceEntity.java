package entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "invoice_payment")
public class InvoiceEntity {

    @Id
    @Column(name = "invoice_id", length = 25)
    private String invoiceId;

    @Column(name = "repair_id", nullable = false, length = 25)
    private String repairId;

    @Column(name = "customer_device")
    private String customerDevice;

    @Column(name = "parts_total", nullable = false)
    private double partsTotal;

    @Column(name = "service_fee", nullable = false)
    private double serviceFee;

    @Column(name = "discount", nullable = false)
    private double discount;

    @Column(name = "net_total", nullable = false)
    private double netTotal;

    @Column(name = "paid_amount", nullable = false)
    private double paidAmount;

    @Column(name = "balance_amount", nullable = false)
    private double balanceAmount;

    @Column(name = "payment_method", length = 50)
    private String paymentMethod;

    @Column(name = "payment_status", length = 30)
    private String paymentStatus;

    @Column(name = "notes", length = 500)
    private String notes;

    public InvoiceEntity() {
    }

    public InvoiceEntity(String invoiceId, String repairId, String customerDevice,
                         double partsTotal, double serviceFee, double discount,
                         double netTotal, double paidAmount, double balanceAmount,
                         String paymentMethod, String paymentStatus, String notes) {
        this.invoiceId = invoiceId;
        this.repairId = repairId;
        this.customerDevice = customerDevice;
        this.partsTotal = partsTotal;
        this.serviceFee = serviceFee;
        this.discount = discount;
        this.netTotal = netTotal;
        this.paidAmount = paidAmount;
        this.balanceAmount = balanceAmount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.notes = notes;
    }

    public String getInvoiceId() { return invoiceId; }
    public void setInvoiceId(String invoiceId) { this.invoiceId = invoiceId; }

    public String getRepairId() { return repairId; }
    public void setRepairId(String repairId) { this.repairId = repairId; }

    public String getCustomerDevice() { return customerDevice; }
    public void setCustomerDevice(String customerDevice) { this.customerDevice = customerDevice; }

    public double getPartsTotal() { return partsTotal; }
    public void setPartsTotal(double partsTotal) { this.partsTotal = partsTotal; }

    public double getServiceFee() { return serviceFee; }
    public void setServiceFee(double serviceFee) { this.serviceFee = serviceFee; }

    public double getDiscount() { return discount; }
    public void setDiscount(double discount) { this.discount = discount; }

    public double getNetTotal() { return netTotal; }
    public void setNetTotal(double netTotal) { this.netTotal = netTotal; }

    public double getPaidAmount() { return paidAmount; }
    public void setPaidAmount(double paidAmount) { this.paidAmount = paidAmount; }

    public double getBalanceAmount() { return balanceAmount; }
    public void setBalanceAmount(double balanceAmount) { this.balanceAmount = balanceAmount; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}