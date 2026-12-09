package service.impl;

import DTO.CustomerDTO;
import DTO.SparePartsDTO;
import entity.CustomerEntity;
import entity.SparePartsEntity;
import repository.CustomerRepository;
import service.CustomerService;

import java.util.ArrayList;
import java.util.List;

public class CustomerServiceimpl implements CustomerService {

    CustomerRepository repository = new CustomerRepository();

    @Override
    public boolean customerDataSaved(CustomerDTO customerDTO) {
        return repository.customerDetailSaved(customerDTO);
    }

    @Override
    public List<CustomerDTO> getAllParts() {
        List<CustomerEntity> customerDTOList = repository.loadAllCustomer();
        List<CustomerDTO> customerDTOS = new ArrayList<>();

        for (CustomerEntity entity : customerDTOList){
            CustomerDTO dto = new CustomerDTO();
            dto.setCustomerId(entity.getCustomerId());
            dto.setFullName(entity.getFullName());
            dto.setEmail(entity.getEmail());
            dto.setAddress(entity.getAddress());
            dto.setPhone(entity.getPhone());

            customerDTOS.add(dto);
        }
        return customerDTOS;
    }

    @Override
    public boolean updateCustomerDataSaved(CustomerDTO customerDTO) {
        return repository.updateCustomerSavedOnTable(customerDTO);
    }

    @Override
    public boolean deleteCustomer(CustomerDTO customerDTO) {
        return repository.deleteCustomerById(customerDTO);
    }
}
