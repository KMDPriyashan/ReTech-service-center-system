package repository;

import DTO.ManageRepairDTO;
import db.HibernateUtil;
import entity.ManageRepairEntity;

public class ManageRepairRepository {
    public boolean manageRepairDataSaved(ManageRepairDTO manageRepairDTO){
        ManageRepairEntity repairEntity = new ManageRepairEntity();

        repairEntity.setRepairId(manageRepairDTO.getRepairId());
        repairEntity.setCustomerName(manageRepairDTO.getCustomerName());
        repairEntity.setDevice(manageRepairDTO.getDevice());
        repairEntity.setRepairStatus(manageRepairDTO.getRepairStatus());
        repairEntity.setServiceCharge(manageRepairDTO.getserviceCharge());
        repairEntity.setAssignedTechnician(manageRepairDTO.getAssignedTechnician());
        repairEntity.setTechnicianNotes(manageRepairDTO.getTechnicianNotes());

        HibernateUtil.executeInTransaction(session -> session.persist(repairEntity));
        return true;
    }
}
