package service;


import DTO.SparePartsDTO;

import java.util.List;

public interface SparePartsService {
    public boolean sparePartsDataSaved(SparePartsDTO sparePartsDTO);
    List<SparePartsDTO> getAllParts();
    boolean updateSparePartsDataSaved(SparePartsDTO sparePartsDTO);
    boolean deleteSparePartsById(String text);
    List<String> getAllPartsName();
}
