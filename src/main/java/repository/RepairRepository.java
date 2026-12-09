package repository;

import DTO.RepairDTO;
import db.HibernateUtil;
import entity.RepairEntity;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class RepairRepository {
    public boolean repairDetailSaved(RepairDTO repairDTO){
        RepairEntity repairEntity = new RepairEntity();

        repairEntity.setRepairId(repairDTO.getRepairId());
        repairEntity.setCustomerId(repairDTO.getCustomerId());
        repairEntity.setDeviceType(repairDTO.getDeviceType());
        repairEntity.setBrand(repairDTO.getBrand());
        repairEntity.setModel(repairDTO.getModel());
        repairEntity.setSerialNumber(repairDTO.getSerialNumber());
        repairEntity.setReceivedDate(repairDTO.getReceivedDate());
        repairEntity.setEstimatedCompletionDate(repairDTO.getEstimatedCompletionDate());
        repairEntity.setAssignedTechnician(repairDTO.getAssignedTechnician());
        repairEntity.setServiceCharge(repairDTO.getServiceCharge());
        repairEntity.setTechnicianNotes(repairDTO.getTechnicianNotes());

        HibernateUtil.executeInTransaction(session -> session.persist(repairEntity));
        return true;

    }

    public List<String> getRepairIdOnTable() {
        List<String> repairIds = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()){
            String getIDs = "SELECT r.repairId FROM ManageRepairEntity r ORDER BY r.repairId ASC";
            Query<String> query = session.createQuery(getIDs, String.class);
            repairIds = query.list();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return repairIds;
    }
}
