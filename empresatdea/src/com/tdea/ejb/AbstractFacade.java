package com.tdea.ejb;

import java.util.List;
import javax.persistence.EntityManager;

/**
 * Clase abstracta que centraliza las operaciones CRUD comunes para todas las entidades.
 * Cada Facade concreta hereda de esta clase y solo provee el EntityManager y el tipo.
 *
 * @param <T> Tipo de la entidad JPA
 */
public abstract class AbstractFacade<T> {

    private final Class<T> entityClass;

    public AbstractFacade(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    /**
     * Cada subclase provee su propio EntityManager inyectado por el contenedor.
     */
    protected abstract EntityManager getEntityManager();

    /** Persiste una nueva entidad. */
    public void create(T entity) {
        getEntityManager().persist(entity);
    }

    /** Actualiza una entidad existente. */
    public void edit(T entity) {
        getEntityManager().merge(entity);
    }

    /** Elimina una entidad. */
    public void remove(T entity) {
        getEntityManager().remove(getEntityManager().merge(entity));
    }

    /** Busca una entidad por su clave primaria. */
    public T find(Object id) {
        return getEntityManager().find(entityClass, id);
    }

    /** Retorna todas las entidades de este tipo. */
    public List<T> findAll() {
        javax.persistence.criteria.CriteriaQuery<T> cq =
                getEntityManager().getCriteriaBuilder().createQuery(entityClass);
        cq.select(cq.from(entityClass));
        return getEntityManager().createQuery(cq).getResultList();
    }

    /** Retorna un rango de entidades (paginación). */
    public List<T> findRange(int[] range) {
        javax.persistence.criteria.CriteriaQuery<T> cq =
                getEntityManager().getCriteriaBuilder().createQuery(entityClass);
        cq.select(cq.from(entityClass));
        javax.persistence.TypedQuery<T> q = getEntityManager().createQuery(cq);
        q.setMaxResults(range[1] - range[0] + 1);
        q.setFirstResult(range[0]);
        return q.getResultList();
    }

    /** Cuenta el total de registros. */
    public int count() {
        javax.persistence.criteria.CriteriaQuery<Long> cq =
                getEntityManager().getCriteriaBuilder().createQuery(Long.class);
        javax.persistence.criteria.Root<T> rt = cq.from(entityClass);
        cq.select(getEntityManager().getCriteriaBuilder().count(rt));
        return ((Long) getEntityManager().createQuery(cq).getSingleResult()).intValue();
    }
}
