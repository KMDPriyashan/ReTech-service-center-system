package repository;

import DTO.ManageRepairDTO;
import db.HibernateUtil;
import entity.CustomerEntity;
import entity.ManageRepairEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Collections;
import java.util.List;

public class ManageRepairRepository {
    public boolean manageRepairDataSaved(ManageRepairDTO manageRepairDTO){
        ManageRepairEntity repairEntity = new ManageRepairEntity();

        repairEntity.setRepairId(manageRepairDTO.getRepairId());
        repairEntity.setCustomerName(manageRepairDTO.getCustomerName());
        repairEntity.setDevice(manageRepairDTO.getDevice());
        repairEntity.setRepairStatus(manageRepairDTO.getRepairStatus());
        repairEntity.setServiceCharge(manageRepairDTO.getServiceCharge());
        repairEntity.setAssignedTechnician(manageRepairDTO.getAssignedTechnician());
        repairEntity.setTechnicianNotes(manageRepairDTO.getTechnicianNotes());

        HibernateUtil.executeInTransaction(session -> session.persist(repairEntity));
        return true;
    }

    public List<ManageRepairEntity> laodRepairData() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<ManageRepairEntity> query = session.createQuery(
                    "FROM ManageRepairEntity", ManageRepairEntity.class
            );
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public boolean updateRepairDataSaved(ManageRepairDTO manageRepairDTO) {
        Transaction transaction = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            transaction = session.beginTransaction();
            ManageRepairEntity existRepairsEntity = session.find(ManageRepairEntity.class, manageRepairDTO.getRepairId());

            existRepairsEntity.setRepairId(manageRepairDTO.getRepairId());
            existRepairsEntity.setCustomerName(manageRepairDTO.getCustomerName());
            existRepairsEntity.setDevice(manageRepairDTO.getDevice());
            existRepairsEntity.setRepairStatus(manageRepairDTO.getRepairStatus());
            existRepairsEntity.setServiceCharge(manageRepairDTO.getServiceCharge());
            existRepairsEntity.setAssignedTechnician(manageRepairDTO.getAssignedTechnician());
            existRepairsEntity.setTechnicianNotes(manageRepairDTO.getTechnicianNotes());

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

    public boolean deleteRepairDataOnTable(String repairId) {
        if (repairId == null || repairId.trim().isEmpty()) {
            return false;
        }
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            ManageRepairEntity existRepairEntity = session.find(ManageRepairEntity.class, repairId);

            if (existRepairEntity == null) {
                return false;
            }

            session.remove(existRepairEntity);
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
