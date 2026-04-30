package com.groupeisi.company.dao;

import com.groupeisi.company.entities.Purchases;
import com.groupeisi.company.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

public class PurchasesDao implements IPurchasesDao {

    private static final Logger log = LoggerFactory.getLogger(PurchasesDao.class);

    @Override
    public Purchases save(Purchases purchase) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(purchase);
            tx.commit();
            log.info("Achat sauvegardé : {}", purchase);
            return purchase;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Erreur lors de la sauvegarde de l'achat", e);
            throw e;
        }
    }

    @Override
    public Purchases update(Purchases purchase) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Purchases updated = session.merge(purchase);
            tx.commit();
            log.info("Achat mis à jour : {}", updated);
            return updated;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Erreur lors de la mise à jour de l'achat", e);
            throw e;
        }
    }

    @Override
    public void delete(Long id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Purchases purchase = session.get(Purchases.class, id);
            if (purchase != null) {
                session.remove(purchase);
                log.info("Achat supprimé id={}", id);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Erreur lors de la suppression de l'achat id={}", id, e);
            throw e;
        }
    }

    @Override
    public Optional<Purchases> findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Purchases purchase = session.get(Purchases.class, id);
            return Optional.ofNullable(purchase);
        } catch (Exception e) {
            log.error("Erreur findById achat id={}", id, e);
            throw e;
        }
    }

    @Override
    public List<Purchases> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM Purchases p JOIN FETCH p.product ORDER BY p.id", Purchases.class).list();
        } catch (Exception e) {
            log.error("Erreur findAll achats", e);
            throw e;
        }
    }
}
