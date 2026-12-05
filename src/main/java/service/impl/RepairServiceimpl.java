package service.impl;

import DTO.RepairDTO;
import repository.RepairRepository;
import service.RepairService;

public class RepairServiceimpl implements RepairService {

    RepairRepository repository = new RepairRepository();

    @Override
    public void repairDataSaved(RepairDTO repairDTO) {
        repository.repairDetailSaved(repairDTO);
    }
}
