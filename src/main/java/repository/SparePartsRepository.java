package repository;

import DTO.SparePartsDTO;
import db.HibernateUtil;
import entity.SparePartsEntity;

public class SparePartsRepository {
    public boolean sparePartsDataSaved(SparePartsDTO sparePartsDTO){

        SparePartsEntity partsEntity = new SparePartsEntity();

        partsEntity.setCode(sparePartsDTO.getCode());
        partsEntity.setPartName(sparePartsDTO.getPartName());
        partsEntity.setCategory(sparePartsDTO.getCategory());
        partsEntity.setCompatibleModel(sparePartsDTO.getCompatibleModel());
        partsEntity.setQuantity(sparePartsDTO.getQuantity());
        partsEntity.setReorderLevel(sparePartsDTO.getReorderLevel());
        partsEntity.setUnitPrice(sparePartsDTO.getUnitPrice());
        partsEntity.setSupplier(sparePartsDTO.getSupplier());

        HibernateUtil.executeInTransaction(session -> session.persist(partsEntity));

        return true;
    }
}
