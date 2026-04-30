package com.groupeisi.company.dao;

import com.groupeisi.company.entities.Product;
import com.groupeisi.company.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

public class ProductDao implements IProductDao {

    private static final Logger log = LoggerFactory.getLogger(ProductDao.class);

    @Override
    public Product save(Product product) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(product);
            tx.commit();
            log.info("Produit sauvegardé : {}", product);
            return product;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Erreur lors de la sauvegarde du produit", e);
            throw e;
        }
    }

    @Override
    public Product update(Product product) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Product updated = session.merge(product);
            tx.commit();
            log.info("Produit mis à jour : {}", updated);
            return updated;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Erreur lors de la mise à jour du produit", e);
            throw e;
        }
    }

    @Override
    public void delete(Long id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Product product = session.get(Product.class, id);
            if (product != null) {
                session.remove(product);
                log.info("Produit supprimé id={}", id);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            log.error("Erreur lors de la suppression du produit id={}", id, e);
            throw e;
        }
    }

    @Override
    public Optional<Product> findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Product product = session.get(Product.class, id);
            return Optional.ofNullable(product);
        } catch (Exception e) {
            log.error("Erreur findById produit id={}", id, e);
            throw e;
        }
    }

    @Override
    public List<Product> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Product ORDER BY id", Product.class).list();
        } catch (Exception e) {
            log.error("Erreur findAll produits", e);
            throw e;
        }
    }
}
