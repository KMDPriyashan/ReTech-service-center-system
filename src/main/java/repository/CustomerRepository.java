package repository;

import DTO.CustomerDTO;
import db.HibernateUtil;
import entity.CustomerEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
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

    public boolean updateCustomerSavedOnTable(CustomerDTO customerDTO) {
        Transaction transaction = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            transaction = session.beginTransaction();
            CustomerEntity existCustomerEntity = session.find(CustomerEntity.class, customerDTO.getCustomerId());

            existCustomerEntity.setCustomerId(customerDTO.getCustomerId());
            existCustomerEntity.setFullName(customerDTO.getFullName());
            existCustomerEntity.setAddress(customerDTO.getAddress());
            existCustomerEntity.setEmail(customerDTO.getEmail());
            existCustomerEntity.setPhone(customerDTO.getPhone());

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

    public boolean deleteCustomerById(CustomerDTO customerDTO) {
        if (customerDTO.getCustomerId() == null || customerDTO.getCustomerId().trim().isEmpty()) {
            return false;
        }

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            CustomerEntity existCustomerEntity = session.find(CustomerEntity.class, customerDTO.getCustomerId());

            if (existCustomerEntity == null) {
                return false;
            }
            session.remove(existCustomerEntity);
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
}
