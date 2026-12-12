package repository;

import db.HibernateUtil;
import entity.InvoiceEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class InvoiceRepository {

    public boolean save(InvoiceEntity entity) {
        if (entity == null || entity.getInvoiceId() == null) {
            return false;
        }

        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(entity);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(InvoiceEntity entity) {
        if (entity == null || entity.getInvoiceId() == null) {
            return false;
        }

        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(entity);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteById(String invoiceId) {
        if (invoiceId == null || invoiceId.isBlank()) {
            return false;
        }

        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            InvoiceEntity entity = session.find(InvoiceEntity.class, invoiceId);
            if (entity != null) {
                session.remove(entity);
            }
            transaction.commit();
            return entity != null;
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public InvoiceEntity findById(String invoiceId) {
        if (invoiceId == null || invoiceId.isBlank()) {
            return null;
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(InvoiceEntity.class, invoiceId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<InvoiceEntity> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<InvoiceEntity> query = session.createQuery(
                    "FROM InvoiceEntity i ORDER BY i.invoiceId DESC",
                    InvoiceEntity.class
            );
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public double sumAllocatedPartsByRepairId(String repairId) {
        if (repairId == null || repairId.isBlank()) {
            return 0.0;
        }
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Query<Double> query = session.createQuery(
                    "SELECT COALESCE(SUM(p.lineTotal), 0.0) FROM PartAllocationEntity p WHERE p.repairId = :repairId",
                    Double.class
            );
            query.setParameter("repairId", repairId);
            Double sum = query.uniqueResult();
            return sum != null ? sum : 0.0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0;
        }
    }
}