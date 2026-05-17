package com.tdea.modelo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;

/**
 * Entidad JPA mapeada a la tabla CUSTOMER de la base de datos sample.
 */
@Entity
@Table(name = "CUSTOMER")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Customer.findAll",      query = "SELECT c FROM Customer c"),
    @NamedQuery(name = "Customer.findByCustomerId", query = "SELECT c FROM Customer c WHERE c.customerId = :customerId"),
    @NamedQuery(name = "Customer.findByName",   query = "SELECT c FROM Customer c WHERE c.name = :name"),
    @NamedQuery(name = "Customer.findByCity",   query = "SELECT c FROM Customer c WHERE c.city = :city"),
    @NamedQuery(name = "Customer.findByState",  query = "SELECT c FROM Customer c WHERE c.state = :state"),
    @NamedQuery(name = "Customer.findByPhone",  query = "SELECT c FROM Customer c WHERE c.phone = :phone"),
    @NamedQuery(name = "Customer.findByFax",    query = "SELECT c FROM Customer c WHERE c.fax = :fax"),
    @NamedQuery(name = "Customer.findByEmail",  query = "SELECT c FROM Customer c WHERE c.email = :email"),
    @NamedQuery(name = "Customer.findByCreditLimit", query = "SELECT c FROM Customer c WHERE c.creditLimit = :creditLimit")
})
public class Customer implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @Column(name = "CUSTOMER_ID")
    private Integer customerId;

    @Column(name = "NAME", length = 30)
    private String name;

    @Column(name = "ADDRESSLINE1", length = 30)
    private String addressline1;

    @Column(name = "ADDRESSLINE2", length = 30)
    private String addressline2;

    @Column(name = "CITY", length = 25)
    private String city;

    @Column(name = "STATE", length = 2)
    private String state;

    @Column(name = "PHONE", length = 12)
    private String phone;

    @Column(name = "FAX", length = 12)
    private String fax;

    @Column(name = "EMAIL", length = 40)
    private String email;

    @Column(name = "CREDIT_LIMIT")
    private BigDecimal creditLimit;

    @JoinColumn(name = "DISCOUNT_CODE", referencedColumnName = "DISCOUNT_CODE")
    @ManyToOne
    private DiscountCode discountCode;

    @JoinColumn(name = "ZIP", referencedColumnName = "ZIP_CODE")
    @ManyToOne
    private MicroMarket zip;

    public Customer() {}

    public Customer(Integer customerId) {
        this.customerId = customerId;
    }

    public Integer getCustomerId() { return customerId; }
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddressline1() { return addressline1; }
    public void setAddressline1(String addressline1) { this.addressline1 = addressline1; }

    public String getAddressline2() { return addressline2; }
    public void setAddressline2(String addressline2) { this.addressline2 = addressline2; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getFax() { return fax; }
    public void setFax(String fax) { this.fax = fax; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public BigDecimal getCreditLimit() { return creditLimit; }
    public void setCreditLimit(BigDecimal creditLimit) { this.creditLimit = creditLimit; }

    public DiscountCode getDiscountCode() { return discountCode; }
    public void setDiscountCode(DiscountCode discountCode) { this.discountCode = discountCode; }

    public MicroMarket getZip() { return zip; }
    public void setZip(MicroMarket zip) { this.zip = zip; }

    @Override
    public int hashCode() {
        return (customerId != null ? customerId.hashCode() : 0);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Customer)) return false;
        Customer other = (Customer) object;
        return (this.customerId != null && this.customerId.equals(other.customerId));
    }

    @Override
    public String toString() {
        return "com.tdea.modelo.Customer[ customerId=" + customerId + " ]";
    }
}
