package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "spare_parts")
public class SparePartsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "partCode", nullable = false)
    private String code;

    @Column(name = "part_name", nullable = false)
    private String partName;

    @Column(name = "category", nullable = false)
    private String category;

    @Column(name = "compatible_model", nullable = false)
    private String compatibleModel;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @Column(name = "reorder_level", nullable = false)
    private int reorderLevel;

    @Column(name = "unit_price", nullable = false)
    private double unitPrice;

    @Column(name = "supplier")
    private String supplier;

    public SparePartsEntity(Integer id, String code, String partName, String category, String compatibleModel, int quantity, int reorderLevel, double unitPrice, String supplier) {
        this.id = id;
        this.code = code;
        this.partName = partName;
        this.category = category;
        this.compatibleModel = compatibleModel;
        this.quantity = quantity;
        this.reorderLevel = reorderLevel;
        this.unitPrice = unitPrice;
        this.supplier = supplier;
    }

    public SparePartsEntity() {
    }

    @Override
    public String toString() {
        return "SparePartsEntity{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", partName='" + partName + '\'' +
                ", category='" + category + '\'' +
                ", compatibleModel='" + compatibleModel + '\'' +
                ", quantity=" + quantity +
                ", reorderLevel=" + reorderLevel +
                ", unitPrice=" + unitPrice +
                ", supplier='" + supplier + '\'' +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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
