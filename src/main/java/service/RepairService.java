package service;

import DTO.CustomerDTO;
import DTO.RepairDTO;

import java.util.List;

public interface RepairService {
    public boolean repairDataSaved(RepairDTO repairDTO);
    List<String> getRepairId();
}
