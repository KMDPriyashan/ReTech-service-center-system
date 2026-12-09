package service.impl;

import DTO.RepairDTO;
import repository.RepairRepository;
import service.RepairService;

import java.util.List;

public class RepairServiceimpl implements RepairService {

    RepairRepository repository = new RepairRepository();

    @Override
    public boolean repairDataSaved(RepairDTO repairDTO) {
        return repository.repairDetailSaved(repairDTO);
    }

    @Override
    public List<String> getRepairId() {
        return repository.getRepairIdOnTable();
    }
}
