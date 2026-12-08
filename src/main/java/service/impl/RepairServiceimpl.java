package service.impl;

import DTO.RepairDTO;
import repository.RepairRepository;
import service.RepairService;

public class RepairServiceimpl implements RepairService {

    RepairRepository repository = new RepairRepository();

    @Override
    public boolean repairDataSaved(RepairDTO repairDTO) {
        return repository.repairDetailSaved(repairDTO);
    }
}
