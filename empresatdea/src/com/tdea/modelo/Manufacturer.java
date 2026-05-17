package com.tdea.modelo;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@Entity
@Table(name = "MANUFACTURER")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Manufacturer.findAll", query = "SELECT m FROM Manufacturer m"),
    @NamedQuery(name = "Manufacturer.findByManufacturerId", query = "SELECT m FROM Manufacturer m WHERE m.manufacturerId = :manufacturerId"),
    @NamedQuery(name = "Manufacturer.findByName", query = "SELECT m FROM Manufacturer m WHERE m.name = :name"),
    @NamedQuery(name = "Manufacturer.findByAddressline1", query = "SELECT m FROM Manufacturer m WHERE m.addressline1 = :addressline1"),
    @NamedQuery(name = "Manufacturer.findByCity", query = "SELECT m FROM Manufacturer m WHERE m.city = :city"),
    @NamedQuery(name = "Manufacturer.findByState", query = "SELECT m FROM Manufacturer m WHERE m.state = :state"),
    @NamedQuery(name = "Manufacturer.findByPhone", query = "SELECT m FROM Manufacturer m WHERE m.phone = :phone"),
    @NamedQuery(name = "Manufacturer.findByFax", query = "SELECT m FROM Manufacturer m WHERE m.fax = :fax"),
    @NamedQuery(name = "Manufacturer.findByEmail", query = "SELECT m FROM Manufacturer m WHERE m.email = :email"),
    @NamedQuery(name = "Manufacturer.findByRep", query = "SELECT m FROM Manufacturer m WHERE m.rep = :rep"),
    @NamedQuery(name = "Manufacturer.findByZip", query = "SELECT m FROM Manufacturer m WHERE m.zip = :zip")
})
public class Manufacturer implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @Column(name = "MANUFACTURER_ID")
    private Integer manufacturerId;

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

    @Column(name = "REP", length = 30)
    private String rep;

    @Column(name = "ZIP", length = 10)
    private String zip;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "manufacturerId")
    private Collection<Product> productCollection;

    public Manufacturer() {}

    public Manufacturer(Integer manufacturerId) { this.manufacturerId = manufacturerId; }

    public Integer getManufacturerId() { return manufacturerId; }
    public void setManufacturerId(Integer manufacturerId) { this.manufacturerId = manufacturerId; }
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
    public String getRep() { return rep; }
    public void setRep(String rep) { this.rep = rep; }
    public String getZip() { return zip; }
    public void setZip(String zip) { this.zip = zip; }

    @XmlTransient
    public Collection<Product> getProductCollection() { return productCollection; }
    public void setProductCollection(Collection<Product> productCollection) { this.productCollection = productCollection; }

    @Override
    public int hashCode() { return (manufacturerId != null ? manufacturerId.hashCode() : 0); }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Manufacturer)) return false;
        Manufacturer other = (Manufacturer) object;
        return (this.manufacturerId != null && this.manufacturerId.equals(other.manufacturerId));
    }

    @Override
    public String toString() { return "com.tdea.modelo.Manufacturer[ manufacturerId=" + manufacturerId + " ]"; }
}
