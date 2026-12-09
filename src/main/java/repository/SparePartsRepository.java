package repository;

import DTO.SparePartsDTO;
import db.HibernateUtil;
import entity.ManageRepairEntity;
import entity.SparePartsEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.awt.*;
import java.util.ArrayList;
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

    public boolean updateSparePartOnTable(SparePartsDTO sparePartsDTO) {
        Transaction transaction = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            transaction = session.beginTransaction();
            SparePartsEntity existSparePartsEntity = session.find(SparePartsEntity.class, sparePartsDTO.getCode());

            existSparePartsEntity.setCode(sparePartsDTO.getCode());
            existSparePartsEntity.setPartName(sparePartsDTO.getPartName());
            existSparePartsEntity.setCategory(sparePartsDTO.getCategory());
            existSparePartsEntity.setCompatibleModel(sparePartsDTO.getCompatibleModel());
            existSparePartsEntity.setQuantity(sparePartsDTO.getQuantity());
            existSparePartsEntity.setReorderLevel(sparePartsDTO.getReorderLevel());
            existSparePartsEntity.setUnitPrice(sparePartsDTO.getUnitPrice());
            existSparePartsEntity.setSupplier(sparePartsDTO.getSupplier());

            transaction.commit();
            return true;

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteSparePartsById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            SparePartsEntity existSparePartsEntity = session.find(SparePartsEntity.class, id);

            if (existSparePartsEntity == null) {
                return false;
            }

            session.remove(existSparePartsEntity);
            transaction.commit();
            return true;

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public List<String> getAllSparePartsOnTable() {
        List<String> spareParts = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()){
            String getNames = "SELECT s.partName FROM SparePartsEntity s ORDER BY s.partName ASC";
            Query<String> query = session.createQuery(getNames, String.class);
            spareParts = query.list();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return spareParts;
    }
}
