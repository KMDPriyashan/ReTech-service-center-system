package repository;

import db.HibernateUtil;
import entity.RepairHistoryEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RepairHistoryRepository {

    public boolean save(RepairHistoryEntity entity) {
        if (entity == null || entity.getRepairId() == null || entity.getRepairId().isBlank()) {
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

    public RepairHistoryEntity findById(String repairId) {
        if (repairId == null || repairId.isBlank()) {
            return null;
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(RepairHistoryEntity.class, repairId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<RepairHistoryEntity> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<RepairHistoryEntity> query = session.createQuery(
                    "FROM RepairHistoryEntity r ORDER BY r.completedDate DESC, r.repairId DESC",
                    RepairHistoryEntity.class
            );
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<RepairHistoryEntity> findFiltered(String keyword, String status, LocalDate fromDate, LocalDate toDate) {
        StringBuilder hql = new StringBuilder("FROM RepairHistoryEntity r WHERE 1=1");

        boolean hasKeyword = keyword != null && !keyword.trim().isEmpty();
        boolean hasStatus = status != null && !status.trim().isEmpty() && !"All Statuses".equalsIgnoreCase(status.trim());
        boolean hasFromDate = fromDate != null;
        boolean hasToDate = toDate != null;

        if (hasKeyword) {
            hql.append(" AND (LOWER(r.repairId) LIKE :kw OR LOWER(r.customerName) LIKE :kw OR LOWER(r.deviceModel) LIKE :kw OR LOWER(r.technician) LIKE :kw OR LOWER(r.partsUsed) LIKE :kw)");
        }
        if (hasStatus) {
            hql.append(" AND LOWER(r.status) = LOWER(:status)");
        }
        if (hasFromDate) {
            hql.append(" AND r.completedDate >= :fromDate");
        }
        if (hasToDate) {
            hql.append(" AND r.completedDate <= :toDate");
        }

        hql.append(" ORDER BY r.completedDate DESC, r.repairId DESC");

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<RepairHistoryEntity> query = session.createQuery(hql.toString(), RepairHistoryEntity.class);

            if (hasKeyword) {
                query.setParameter("kw", "%" + keyword.trim().toLowerCase() + "%");
            }
            if (hasStatus) {
                query.setParameter("status", status.trim());
            }
            if (hasFromDate) {
                query.setParameter("fromDate", fromDate);
            }
            if (hasToDate) {
                query.setParameter("toDate", toDate);
            }

            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}