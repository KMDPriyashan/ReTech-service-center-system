package service.impl;

import DTO.PartAllocationDTO;
import entity.PartAllocationEntity;
import repository.partAllocatedRepository;
import service.partAllocatedService;

import java.util.ArrayList;
import java.util.List;

public class partAllocatedServiceimpl implements partAllocatedService {
    partAllocatedRepository repository = new partAllocatedRepository();

    @Override
    public boolean allocatedPartsDataSaved(PartAllocationDTO partAllocationDTO) {
        return repository.allocatedPartDataSaved(partAllocationDTO);

    }

    @Override
    public List<PartAllocationDTO> getAllPartsAllocation() {
        List<PartAllocationEntity> allocationEntityList = repository.getAllPartsAllocation();
        List<PartAllocationDTO> allocationDTOList = new ArrayList<>();

        for (PartAllocationEntity entity : allocationEntityList) {
            PartAllocationDTO dto = new PartAllocationDTO();
            dto.setAllocationId(entity.getAllocationId());
            dto.setRepairId(entity.getRepairId());
            dto.setDeviceAndCustomer(entity.getDeviceAndCustomer());
            dto.setPartName(entity.getPartName());
            dto.setStock(entity.getStock());
            dto.setUnitPrice(entity.getUnitPrice());
            dto.setAllocatedQty(entity.getAllocatedQty());
            dto.setLineTotal(entity.getLineTotal());
            dto.setAllocateNote(entity.getAllocateNote());

            allocationDTOList.add(dto);
        }

        return allocationDTOList;

    }

    @Override
    public boolean deleteAllocation(String id) {
        return repository.deleteAllocationOnTable(id);
    }
}
