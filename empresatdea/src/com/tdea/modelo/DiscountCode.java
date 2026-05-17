package com.tdea.modelo;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@Entity
@Table(name = "DISCOUNT_CODE")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "DiscountCode.findAll", query = "SELECT d FROM DiscountCode d"),
    @NamedQuery(name = "DiscountCode.findByDiscountCode", query = "SELECT d FROM DiscountCode d WHERE d.discountCode = :discountCode"),
    @NamedQuery(name = "DiscountCode.findByRate", query = "SELECT d FROM DiscountCode d WHERE d.rate = :rate")
})
public class DiscountCode implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @Column(name = "DISCOUNT_CODE", length = 1)
    private String discountCode;

    @Column(name = "RATE", precision = 4, scale = 2)
    private java.math.BigDecimal rate;

    @OneToMany(mappedBy = "discountCode")
    private Collection<Customer> customerCollection;

    public DiscountCode() {}

    public DiscountCode(String discountCode) {
        this.discountCode = discountCode;
    }

    public String getDiscountCode() { return discountCode; }
    public void setDiscountCode(String discountCode) { this.discountCode = discountCode; }

    public java.math.BigDecimal getRate() { return rate; }
    public void setRate(java.math.BigDecimal rate) { this.rate = rate; }

    @XmlTransient
    public Collection<Customer> getCustomerCollection() { return customerCollection; }
    public void setCustomerCollection(Collection<Customer> customerCollection) { this.customerCollection = customerCollection; }

    @Override
    public int hashCode() {
        return (discountCode != null ? discountCode.hashCode() : 0);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof DiscountCode)) return false;
        DiscountCode other = (DiscountCode) object;
        return (this.discountCode != null && this.discountCode.equals(other.discountCode));
    }

    @Override
    public String toString() {
        return "com.tdea.modelo.DiscountCode[ discountCode=" + discountCode + " ]";
    }
}
