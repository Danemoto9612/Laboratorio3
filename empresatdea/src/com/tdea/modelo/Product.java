package com.tdea.modelo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@Entity
@Table(name = "PRODUCT")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Product.findAll", query = "SELECT p FROM Product p"),
    @NamedQuery(name = "Product.findByProductId", query = "SELECT p FROM Product p WHERE p.productId = :productId"),
    @NamedQuery(name = "Product.findByProductCode", query = "SELECT p FROM Product p WHERE p.productCode = :productCode"),
    @NamedQuery(name = "Product.findByPurchaseCost", query = "SELECT p FROM Product p WHERE p.purchaseCost = :purchaseCost"),
    @NamedQuery(name = "Product.findByQuantityOnHand", query = "SELECT p FROM Product p WHERE p.quantityOnHand = :quantityOnHand"),
    @NamedQuery(name = "Product.findByMarkup", query = "SELECT p FROM Product p WHERE p.markup = :markup"),
    @NamedQuery(name = "Product.findByAvailable", query = "SELECT p FROM Product p WHERE p.available = :available"),
    @NamedQuery(name = "Product.findByDescription", query = "SELECT p FROM Product p WHERE p.description = :description")
})
public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @Column(name = "PRODUCT_ID")
    private Integer productId;

    @Column(name = "PRODUCT_CODE", length = 2)
    private String productCode;

    @Column(name = "PURCHASE_COST", precision = 12, scale = 2)
    private BigDecimal purchaseCost;

    @Column(name = "QUANTITY_ON_HAND")
    private Integer quantityOnHand;

    @Column(name = "MARKUP", precision = 4, scale = 2)
    private BigDecimal markup;

    @Column(name = "AVAILABLE", length = 1)
    private String available;

    @Column(name = "DESCRIPTION", length = 50)
    private String description;

    @JoinColumn(name = "MANUFACTURER_ID", referencedColumnName = "MANUFACTURER_ID")
    @ManyToOne
    private Manufacturer manufacturerId;

    @JoinColumn(name = "PRODUCT_CODE", referencedColumnName = "PROD_CODE", insertable = false, updatable = false)
    @ManyToOne
    private ProductCode productCodeRel;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "product")
    private Collection<PurchaseOrder> purchaseOrderCollection;

    public Product() {}

    public Product(Integer productId) { this.productId = productId; }

    public Integer getProductId() { return productId; }
    public void setProductId(Integer productId) { this.productId = productId; }
    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }
    public BigDecimal getPurchaseCost() { return purchaseCost; }
    public void setPurchaseCost(BigDecimal purchaseCost) { this.purchaseCost = purchaseCost; }
    public Integer getQuantityOnHand() { return quantityOnHand; }
    public void setQuantityOnHand(Integer quantityOnHand) { this.quantityOnHand = quantityOnHand; }
    public BigDecimal getMarkup() { return markup; }
    public void setMarkup(BigDecimal markup) { this.markup = markup; }
    public String getAvailable() { return available; }
    public void setAvailable(String available) { this.available = available; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Manufacturer getManufacturerId() { return manufacturerId; }
    public void setManufacturerId(Manufacturer manufacturerId) { this.manufacturerId = manufacturerId; }
    public ProductCode getProductCodeRel() { return productCodeRel; }
    public void setProductCodeRel(ProductCode productCodeRel) { this.productCodeRel = productCodeRel; }

    @XmlTransient
    public Collection<PurchaseOrder> getPurchaseOrderCollection() { return purchaseOrderCollection; }
    public void setPurchaseOrderCollection(Collection<PurchaseOrder> purchaseOrderCollection) { this.purchaseOrderCollection = purchaseOrderCollection; }

    @Override
    public int hashCode() { return (productId != null ? productId.hashCode() : 0); }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Product)) return false;
        Product other = (Product) object;
        return (this.productId != null && this.productId.equals(other.productId));
    }

    @Override
    public String toString() { return "com.tdea.modelo.Product[ productId=" + productId + " ]"; }
}
