package service;

import DTO.PartAllocationDTO;

import java.util.List;

public interface partAllocatedService {
    boolean allocatedPartsDataSaved(PartAllocationDTO partAllocationDTO);
    List<PartAllocationDTO> getAllPartsAllocation();
    boolean deleteAllocation(String id);
}
