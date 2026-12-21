
package com.example.customer_api.service;

import com.example.customer_api.dto.CustomerRequest;
import com.example.customer_api.dto.CustomerResponse;
import com.example.customer_api.exception.ResourceNotFoundException;
import com.example.customer_api.model.Customer;
import com.example.customer_api.repository.CustomerRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(customer -> new CustomerResponse(
                        customer.getId(),
                        customer.getName(),
                        customer.getEmail()))
                .collect(Collectors.toList());
    }

    public CustomerResponse getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id);

        if (customer == null) {
            throw new ResourceNotFoundException(
                    "Customer not found with id: " + id);
        }

        return new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getEmail());
    }

    public CustomerResponse createCustomer(CustomerRequest request) {
        Customer customer = new Customer(
                null,
                request.getName(),
                request.getEmail());

        Customer savedCustomer = customerRepository.save(customer);

        return new CustomerResponse(
                savedCustomer.getId(),
                savedCustomer.getName(),
                savedCustomer.getEmail());
    }

    public CustomerResponse updateCustomer(Long id, CustomerRequest request) {
        Customer existingCustomer = customerRepository.findById(id);

        if (existingCustomer == null) {
            throw new ResourceNotFoundException(
                    "Customer not found with id: " + id);
        }

        existingCustomer.setName(request.getName());
        existingCustomer.setEmail(request.getEmail());

        return new CustomerResponse(
                existingCustomer.getId(),
                existingCustomer.getName(),
                existingCustomer.getEmail());
    }

    public boolean deleteCustomerById(Long id) {
        Customer customer = customerRepository.findById(id);

        if (customer == null) {
            throw new ResourceNotFoundException(
                    "Customer not found with id: " + id);
        }

        customerRepository.delete(customer);
        return true;
    }
    // Search customers by name or email
public List<CustomerResponse> searchCustomers(String keyword) {

    return customerRepository.search(keyword)
            .stream()
            .map(customer -> new CustomerResponse(
                    customer.getId(),
                    customer.getName(),
                    customer.getEmail()))
            .collect(Collectors.toList());
}

// Get customers with pagination
public List<CustomerResponse> getCustomersPage(int page, int size) {

    if (page < 0) {
        throw new IllegalArgumentException(
                "Page number cannot be negative");
    }

    if (size <= 0) {
        throw new IllegalArgumentException(
                "Page size must be greater than zero");
    }

    return customerRepository.findPage(page, size)
            .stream()
            .map(customer -> new CustomerResponse(
                    customer.getId(),
                    customer.getName(),
                    customer.getEmail()))
            .collect(Collectors.toList());
}
}
