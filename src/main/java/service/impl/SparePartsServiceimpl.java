package service.impl;

import DTO.SparePartsDTO;
import db.HibernateUtil;
import entity.ManageRepairEntity;
import entity.SparePartsEntity;
import org.hibernate.Session;
import org.hibernate.query.Query;
import repository.SparePartsRepository;
import service.SparePartsService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class SparePartsServiceimpl implements SparePartsService {

    SparePartsRepository repository = new SparePartsRepository();

    @Override
    public boolean sparePartsDataSaved(SparePartsDTO sparePartsDTO) {
        return repository.sparePartsDataSaved(sparePartsDTO);
    }

    @Override
    public List<SparePartsDTO> getAllParts() {
        List<SparePartsEntity> sparePartsEntityList = repository.loadAllRepairParts();
        List<SparePartsDTO> sparePartsDTOS = new ArrayList<>();

        for (SparePartsEntity entity : sparePartsEntityList){
            SparePartsDTO dto = new SparePartsDTO();
            dto.setCode(entity.getCode());
            dto.setPartName(entity.getPartName());
            dto.setCategory(entity.getCategory());
            dto.setCompatibleModel(entity.getCompatibleModel());
            dto.setQuantity(entity.getQuantity());
            dto.setReorderLevel(entity.getReorderLevel());
            dto.setUnitPrice(entity.getUnitPrice());
            dto.setSupplier(entity.getSupplier());

            sparePartsDTOS.add(dto);
        }
        return sparePartsDTOS;
    }

    @Override
    public boolean updateSparePartsDataSaved(SparePartsDTO sparePartsDTO) {
        return repository.updateSparePartOnTable(sparePartsDTO);
    }

    @Override
    public boolean deleteSparePartsById(String id) {
        repository.deleteSparePartsById(id);
        return false;
    }

    @Override
    public List<String> getAllPartsName() {
        return repository.getAllSparePartsOnTable();
    }
}
