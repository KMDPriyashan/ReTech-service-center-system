package service;

import DTO.CustomerDTO;

import java.util.List;

public interface CustomerService {
    public boolean customerDataSaved(CustomerDTO customerDTO);
    List<CustomerDTO> getAllParts();

    boolean updateCustomerDataSaved(CustomerDTO customerDTO);

    boolean deleteCustomer(CustomerDTO customerDTO);
}
