package service.impl;

import DTO.ManageRepairDTO;
import entity.ManageRepairEntity;
import repository.ManageRepairRepository;
import service.ManageRepairService;

import java.util.ArrayList;
import java.util.List;

public class ManageRepairServiceimpl implements ManageRepairService {

    ManageRepairRepository repository = new ManageRepairRepository();

    @Override
    public void manageRepairDetailSaved(ManageRepairDTO manageRepairDTO) {
        boolean repairDataSaved = repository.manageRepairDataSaved(manageRepairDTO);
    }

    public List<ManageRepairDTO> getAllRepairs() {
        List<ManageRepairEntity> manageRepairEntityList = repository.laodRepairData();
        List<ManageRepairDTO> manageRepairDTOList = new ArrayList<>();

        for (ManageRepairEntity entity : manageRepairEntityList) {
            ManageRepairDTO dto = new ManageRepairDTO();
            dto.setRepairId(entity.getRepairId());
            dto.setCustomerName(entity.getCustomerName());
            dto.setDevice(entity.getDevice());
            dto.setRepairStatus(entity.getRepairStatus());
            dto.setAssignedTechnician(entity.getAssignedTechnician());
            dto.setServiceCharge(entity.getServiceCharge());
            dto.setTechnicianNotes(entity.getTechnicianNotes());

            manageRepairDTOList.add(dto);
        }

        return manageRepairDTOList;
    }

    @Override
    public boolean updateRapairDataSaved(ManageRepairDTO manageRepairDTO) {
        return repository.updateRepairDataSaved(manageRepairDTO);
    }

    @Override
    public boolean deleteRepairData(String repairId) {
        return repository.deleteRepairDataOnTable(repairId);
    }
}
