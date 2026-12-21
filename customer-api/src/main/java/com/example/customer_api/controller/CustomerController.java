package com.example.customer_api.controller;

import jakarta.validation.Valid;
import com.example.customer_api.dto.ApiResponse;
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
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> getAllCustomers() {

        List<CustomerResponse> customers = customerService.getAllCustomers();

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Customers retrieved successfully", customers));
    }

    // GET: Get customer by ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerById(
            @PathVariable Long id) {

        CustomerResponse customer = customerService.getCustomerById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Customer retrieved successfully", customer));
    }

    // POST: Create customer
    @PostMapping
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(
            @Valid @RequestBody CustomerRequest request) {

        CustomerResponse createdCustomer = customerService.createCustomer(request);

        return ResponseEntity.status(201).body(
                new ApiResponse<>(true, "Customer created successfully", createdCustomer));
    }

    // PUT: Update customer
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> updateCustomer(
            @PathVariable Long id,
            @Valid @RequestBody CustomerRequest request) {

        CustomerResponse updatedCustomer = customerService.updateCustomer(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Customer updated successfully", updatedCustomer));
    }

    // DELETE: Delete customer
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCustomer(@PathVariable Long id) {

        customerService.deleteCustomerById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Customer deleted successfully", null));
    }

    // GET: Search customers by name or email
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> searchCustomers(
            @RequestParam String keyword) {

        List<CustomerResponse> customers = customerService.searchCustomers(keyword);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Search completed successfully", customers));
    }

    // GET: Get customers with pagination
    @GetMapping("/page")
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> getCustomersPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        List<CustomerResponse> customers = customerService.getCustomersPage(page, size);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Customers retrieved successfully", customers));
    }
}