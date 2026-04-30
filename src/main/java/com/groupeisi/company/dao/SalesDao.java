package com.groupeisi.company.dao;

import com.groupeisi.company.entities.Sales;
import com.groupeisi.company.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

public class SalesDao implements ISalesDao {

    private static final Logger log = LoggerFactory.getLogger(SalesDao.class);

    @Override
    public Sales save(Sales sale) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(sale);
            tx.commit();
            log.info("Vente sauvegardée : {}", sale);
            return sale;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Erreur lors de la sauvegarde de la vente", e);
            throw e;
        }
    }

    @Override
    public Sales update(Sales sale) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Sales updated = session.merge(sale);
            tx.commit();
            log.info("Vente mise à jour : {}", updated);
            return updated;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Erreur lors de la mise à jour de la vente", e);
            throw e;
        }
    }

    @Override
    public void delete(Long id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Sales sale = session.get(Sales.class, id);
            if (sale != null) {
                session.remove(sale);
                log.info("Vente supprimée id={}", id);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Erreur lors de la suppression de la vente id={}", id, e);
            throw e;
        }
    }

    @Override
    public Optional<Sales> findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Sales sale = session.get(Sales.class, id);
            return Optional.ofNullable(sale);
        } catch (Exception e) {
            log.error("Erreur findById vente id={}", id, e);
            throw e;
        }
    }

    @Override
    public List<Sales> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM Sales s JOIN FETCH s.product ORDER BY s.id", Sales.class).list();
        } catch (Exception e) {
            log.error("Erreur findAll ventes", e);
            throw e;
        }
    }
}
