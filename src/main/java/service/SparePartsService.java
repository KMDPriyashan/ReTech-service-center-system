package service;


import DTO.SparePartsDTO;

import java.util.List;

public interface SparePartsService {
    public boolean sparePartsDataSaved(SparePartsDTO sparePartsDTO);
    List<SparePartsDTO> getAllParts();
}
