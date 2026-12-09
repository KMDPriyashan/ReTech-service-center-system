package repository;

import DTO.CustomerDTO;
import db.HibernateUtil;
import entity.CustomerEntity;
import entity.SparePartsEntity;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.Collections;
import java.util.List;

public class CustomerRepository {
    public boolean customerDetailSaved(CustomerDTO customerDTO){

        CustomerEntity customerEntity = new CustomerEntity();

        customerEntity.setCustomerId(customerDTO.getCustomerId());
        customerEntity.setFullName(customerDTO.getFullName());
        customerEntity.setEmail(customerDTO.getEmail());
        customerEntity.setAddress(customerDTO.getAddress());
        customerEntity.setPhone(customerDTO.getPhone());

        HibernateUtil.executeInTransaction(session -> session.persist(customerEntity));
        return true;

    }

    public List<CustomerEntity> loadAllCustomer() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<CustomerEntity> query = session.createQuery(
                    "FROM CustomerEntity", CustomerEntity.class
            );
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}
