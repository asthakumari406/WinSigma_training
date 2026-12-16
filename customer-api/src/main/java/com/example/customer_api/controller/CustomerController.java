
package com.example.customer_api.controller;
import jakarta.validation.Valid;
import com.example.customer_api.dto.CustomerRequest;
import com.example.customer_api.dto.CustomerResponse;
import com.example.customer_api.service.CustomerService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // GET: Get all customers
    @GetMapping
    public ResponseEntity<List<CustomerResponse>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    // GET: Get customer by ID
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(
            @PathVariable Long id) {

        CustomerResponse customer = customerService.getCustomerById(id);

        if (customer == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(customer);
    }

    // POST: Create customer
    @PostMapping
public ResponseEntity<CustomerResponse> createCustomer(
        @Valid @RequestBody CustomerRequest request) {

        CustomerResponse createdCustomer =
                customerService.createCustomer(request);

        return ResponseEntity.ok(createdCustomer);
    }

    // PUT: Update customer
    @PutMapping("/{id}")
public ResponseEntity<CustomerResponse> updateCustomer(
        @PathVariable Long id,
        @Valid @RequestBody CustomerRequest request) {

        CustomerResponse updatedCustomer =
                customerService.updateCustomer(id, request);

        if (updatedCustomer == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedCustomer);
    }

    // DELETE: Delete customer
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {

        boolean deleted = customerService.deleteCustomerById(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
