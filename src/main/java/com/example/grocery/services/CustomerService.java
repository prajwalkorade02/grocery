
package com.example.grocery.services;

import com.example.grocery.exceptions.ResourceNotFoundException;
import com.example.grocery.models.CustomerEntity;
import com.example.grocery.repositoryservices.CustomerRepositoryService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepositoryService customerRepositoryService;

    public CustomerService(CustomerRepositoryService customerRepositoryService) {
        this.customerRepositoryService = customerRepositoryService;
    }

    public CustomerEntity createCustomer(CustomerEntity customer) {
        return customerRepositoryService.save(customer);
    }

    public List<CustomerEntity> getAllCustomers() {
        return customerRepositoryService.findAll();
    }

    public CustomerEntity getCustomerById(Long id) {
        return customerRepositoryService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with id: " + id));
    }

    public CustomerEntity updateCustomer(Long id, CustomerEntity updatedCustomer) {
        CustomerEntity existingCustomer = getCustomerById(id);

        existingCustomer.setName(updatedCustomer.getName());
        existingCustomer.setEmail(updatedCustomer.getEmail());
        existingCustomer.setAddress(updatedCustomer.getAddress());
        existingCustomer.setPhone(updatedCustomer.getPhone());

        return customerRepositoryService.save(existingCustomer);
    }

    public void deleteCustomer(Long id) {
        CustomerEntity existingCustomer = getCustomerById(id);
        customerRepositoryService.deleteById(existingCustomer.getId());
    }
}
