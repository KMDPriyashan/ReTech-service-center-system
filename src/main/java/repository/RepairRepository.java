package repository;

import DTO.RepairDTO;
import db.HibernateUtil;
import entity.RepairEntity;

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
}
