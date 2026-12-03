package repository;

import DTO.CustomerDTO;
import db.HibernateUtil;
import entity.CustomerEntity;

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

}
