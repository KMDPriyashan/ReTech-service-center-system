package repository;

import DTO.ManageRepairDTO;
import db.HibernateUtil;
import entity.ManageRepairEntity;
import org.hibernate.Session;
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
}
