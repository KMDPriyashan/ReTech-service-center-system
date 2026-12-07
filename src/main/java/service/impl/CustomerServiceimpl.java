package service.impl;

import DTO.CustomerDTO;
import repository.CustomerRepository;
import service.CustomerService;

public class CustomerServiceimpl implements CustomerService {

    CustomerRepository repository = new CustomerRepository();

    @Override
    public boolean customerDataSaved(CustomerDTO customerDTO) {
        return repository.customerDetailSaved(customerDTO);
    }
}
