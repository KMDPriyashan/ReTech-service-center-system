package service;

import DTO.ManageRepairDTO;
import DTO.RepairDTO;

import java.util.List;

public interface ManageRepairService {
    public void manageRepairDetailSaved(ManageRepairDTO manageRepairDTO);
    List<ManageRepairDTO> getAllRepairs();

    boolean updateRapairDataSaved(ManageRepairDTO manageRepairDTO);

    boolean deleteRepairData(String repairId);
}
