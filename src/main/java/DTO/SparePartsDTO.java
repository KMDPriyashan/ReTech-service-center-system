package DTO;

public class SparePartsDTO {

    private String code;
    private String partName;
    private String category;
    private String compatibleModel;
    private int quantity;
    private int reorderLevel;
    private double unitPrice;
    private String supplier;

    public SparePartsDTO(String code, String partName, String category, String compatibleModel, int quantity, int reorderLevel, double unitPrice, String supplier) {
        this.code = code;
        this.partName = partName;
        this.category = category;
        this.compatibleModel = compatibleModel;
        this.quantity = quantity;
        this.reorderLevel = reorderLevel;
        this.unitPrice = unitPrice;
        this.supplier = supplier;
    }

    public SparePartsDTO() {
    }

    @Override
    public String toString() {
        return "SparePartsDTO{" +
                "code='" + code + '\'' +
                ", partName='" + partName + '\'' +
                ", category='" + category + '\'' +
                ", compatibleModel='" + compatibleModel + '\'' +
                ", quantity=" + quantity +
                ", reorderLevel=" + reorderLevel +
                ", unitPrice=" + unitPrice +
                ", supplier='" + supplier + '\'' +
                '}';
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCompatibleModel() {
        return compatibleModel;
    }

    public void setCompatibleModel(String compatibleModel) {
        this.compatibleModel = compatibleModel;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    public void setReorderLevel(int reorderLevel) {
        this.reorderLevel = reorderLevel;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }
}
