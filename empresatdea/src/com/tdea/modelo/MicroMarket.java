package com.tdea.modelo;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@Entity
@Table(name = "MICRO_MARKET")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MicroMarket.findAll", query = "SELECT m FROM MicroMarket m"),
    @NamedQuery(name = "MicroMarket.findByZipCode", query = "SELECT m FROM MicroMarket m WHERE m.zipCode = :zipCode"),
    @NamedQuery(name = "MicroMarket.findByRadius", query = "SELECT m FROM MicroMarket m WHERE m.radius = :radius"),
    @NamedQuery(name = "MicroMarket.findByAreaLenth", query = "SELECT m FROM MicroMarket m WHERE m.areaLenth = :areaLenth"),
    @NamedQuery(name = "MicroMarket.findByAreaWidth", query = "SELECT m FROM MicroMarket m WHERE m.areaWidth = :areaWidth")
})
public class MicroMarket implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @Column(name = "ZIP_CODE", length = 10)
    private String zipCode;

    @Column(name = "RADIUS")
    private Double radius;

    @Column(name = "AREA_LENTH")
    private Double areaLenth;

    @Column(name = "AREA_WIDTH")
    private Double areaWidth;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "zip")
    private Collection<Customer> customerCollection;

    public MicroMarket() {}

    public MicroMarket(String zipCode) { this.zipCode = zipCode; }

    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }
    public Double getRadius() { return radius; }
    public void setRadius(Double radius) { this.radius = radius; }
    public Double getAreaLenth() { return areaLenth; }
    public void setAreaLenth(Double areaLenth) { this.areaLenth = areaLenth; }
    public Double getAreaWidth() { return areaWidth; }
    public void setAreaWidth(Double areaWidth) { this.areaWidth = areaWidth; }

    @XmlTransient
    public Collection<Customer> getCustomerCollection() { return customerCollection; }
    public void setCustomerCollection(Collection<Customer> customerCollection) { this.customerCollection = customerCollection; }

    @Override
    public int hashCode() { return (zipCode != null ? zipCode.hashCode() : 0); }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof MicroMarket)) return false;
        MicroMarket other = (MicroMarket) object;
        return (this.zipCode != null && this.zipCode.equals(other.zipCode));
    }

    @Override
    public String toString() { return "com.tdea.modelo.MicroMarket[ zipCode=" + zipCode + " ]"; }
}
