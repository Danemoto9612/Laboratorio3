package com.tdea.modelo;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@Entity
@Table(name = "PRODUCT_CODE")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ProductCode.findAll", query = "SELECT p FROM ProductCode p"),
    @NamedQuery(name = "ProductCode.findByProdCode", query = "SELECT p FROM ProductCode p WHERE p.prodCode = :prodCode"),
    @NamedQuery(name = "ProductCode.findByDiscountCode", query = "SELECT p FROM ProductCode p WHERE p.discountCode = :discountCode"),
    @NamedQuery(name = "ProductCode.findByDescription", query = "SELECT p FROM ProductCode p WHERE p.description = :description")
})
public class ProductCode implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @Column(name = "PROD_CODE", length = 2)
    private String prodCode;

    @Column(name = "DISCOUNT_CODE", length = 1)
    private String discountCode;

    @Column(name = "DESCRIPTION", length = 10)
    private String description;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "productCodeRel")
    private Collection<Product> productCollection;

    public ProductCode() {}

    public ProductCode(String prodCode) { this.prodCode = prodCode; }

    public String getProdCode() { return prodCode; }
    public void setProdCode(String prodCode) { this.prodCode = prodCode; }
    public String getDiscountCode() { return discountCode; }
    public void setDiscountCode(String discountCode) { this.discountCode = discountCode; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @XmlTransient
    public Collection<Product> getProductCollection() { return productCollection; }
    public void setProductCollection(Collection<Product> productCollection) { this.productCollection = productCollection; }

    @Override
    public int hashCode() { return (prodCode != null ? prodCode.hashCode() : 0); }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ProductCode)) return false;
        ProductCode other = (ProductCode) object;
        return (this.prodCode != null && this.prodCode.equals(other.prodCode));
    }

    @Override
    public String toString() { return "com.tdea.modelo.ProductCode[ prodCode=" + prodCode + " ]"; }
}
