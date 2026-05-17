// ============================================================
// DiscountCodeFacade.java
// ============================================================
package com.tdea.ejb;

import com.tdea.modelo.DiscountCode;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class DiscountCodeFacade extends AbstractFacade<DiscountCode> {

    @PersistenceContext(unitName = "miempresatdeaPU")
    private EntityManager em;

    public DiscountCodeFacade() { super(DiscountCode.class); }

    @Override
    protected EntityManager getEntityManager() { return em; }
}

// ============================================================
// ManufacturerFacade.java
// ============================================================
package com.tdea.ejb;

import com.tdea.modelo.Manufacturer;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class ManufacturerFacade extends AbstractFacade<Manufacturer> {

    @PersistenceContext(unitName = "miempresatdeaPU")
    private EntityManager em;

    public ManufacturerFacade() { super(Manufacturer.class); }

    @Override
    protected EntityManager getEntityManager() { return em; }
}

// ============================================================
// MicroMarketFacade.java
// ============================================================
package com.tdea.ejb;

import com.tdea.modelo.MicroMarket;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class MicroMarketFacade extends AbstractFacade<MicroMarket> {

    @PersistenceContext(unitName = "miempresatdeaPU")
    private EntityManager em;

    public MicroMarketFacade() { super(MicroMarket.class); }

    @Override
    protected EntityManager getEntityManager() { return em; }
}

// ============================================================
// ProductFacade.java
// ============================================================
package com.tdea.ejb;

import com.tdea.modelo.Product;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class ProductFacade extends AbstractFacade<Product> {

    @PersistenceContext(unitName = "miempresatdeaPU")
    private EntityManager em;

    public ProductFacade() { super(Product.class); }

    @Override
    protected EntityManager getEntityManager() { return em; }
}

// ============================================================
// ProductCodeFacade.java
// ============================================================
package com.tdea.ejb;

import com.tdea.modelo.ProductCode;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class ProductCodeFacade extends AbstractFacade<ProductCode> {

    @PersistenceContext(unitName = "miempresatdeaPU")
    private EntityManager em;

    public ProductCodeFacade() { super(ProductCode.class); }

    @Override
    protected EntityManager getEntityManager() { return em; }
}

// ============================================================
// PurchaseOrderFacade.java
// ============================================================
package com.tdea.ejb;

import com.tdea.modelo.PurchaseOrder;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class PurchaseOrderFacade extends AbstractFacade<PurchaseOrder> {

    @PersistenceContext(unitName = "miempresatdeaPU")
    private EntityManager em;

    public PurchaseOrderFacade() { super(PurchaseOrder.class); }

    @Override
    protected EntityManager getEntityManager() { return em; }
}
