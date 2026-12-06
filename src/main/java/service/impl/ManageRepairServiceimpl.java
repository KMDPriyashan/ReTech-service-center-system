package service.impl;

import DTO.ManageRepairDTO;
import repository.ManageRepairRepository;
import service.ManageRepairService;

public class ManageRepairServiceimpl implements ManageRepairService {

    ManageRepairRepository repository = new ManageRepairRepository();

    @Override
    public void manageRepairDetailSaved(ManageRepairDTO manageRepairDTO) {
        repository.manageRepairDataSaved(manageRepairDTO);
    }
}
