package repository;

import DTO.PartAllocationDTO;
import db.HibernateUtil;
import entity.PartAllocationEntity;
import entity.SparePartsEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Collections;
import java.util.List;

public class partAllocatedRepository {
    public boolean allocatedPartDataSaved(PartAllocationDTO partAllocationDTO) {
        if (partAllocationDTO == null || partAllocationDTO.getAllocationId() == null) {
            return false;
        }

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            PartAllocationEntity entity = new PartAllocationEntity();
            entity.setAllocationId(partAllocationDTO.getAllocationId());
            entity.setRepairId(partAllocationDTO.getRepairId());
            entity.setDeviceAndCustomer(partAllocationDTO.getDeviceAndCustomer());
            entity.setPartName(partAllocationDTO.getPartName());
            entity.setStock(partAllocationDTO.getStock());
            entity.setUnitPrice(partAllocationDTO.getUnitPrice());
            entity.setAllocatedQty(partAllocationDTO.getAllocatedQty());
            entity.setLineTotal(partAllocationDTO.getLineTotal());
            entity.setAllocateNote(partAllocationDTO.getAllocateNote());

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

    public List<PartAllocationEntity> getAllPartsAllocation() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<PartAllocationEntity> query = session.createQuery(
                    "FROM PartAllocationEntity", PartAllocationEntity.class
            );
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public boolean deleteAllocationOnTable(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            PartAllocationEntity partAllocation = session.find(PartAllocationEntity.class, id);

            if (partAllocation == null) {
                return false;
            }

            session.remove(partAllocation);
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
}
