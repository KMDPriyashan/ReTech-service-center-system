package repository;

import DTO.SparePartsDTO;
import db.HibernateUtil;
import entity.ManageRepairEntity;
import entity.SparePartsEntity;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.awt.*;
import java.util.Collections;
import java.util.List;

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

    public List<SparePartsEntity> loadAllRepairParts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<SparePartsEntity> query = session.createQuery(
                    "FROM SparePartsEntity", SparePartsEntity.class
            );
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}
