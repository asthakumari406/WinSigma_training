
package com.example.customer_api;

import com.example.customer_api.dto.CustomerRequest;
import com.example.customer_api.dto.CustomerResponse;
import com.example.customer_api.exception.ResourceNotFoundException;
import com.example.customer_api.model.Customer;
import com.example.customer_api.repository.CustomerRepository;
import com.example.customer_api.service.CustomerService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.ArgumentCaptor;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTests {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    private List<Customer> customers;

    @BeforeEach
    void setUp() {
        customers = List.of(
                new Customer(1L, "Astha", "astha@gmail.com"),
                new Customer(2L, "Rahul", "rahul@gmail.com"),
                new Customer(3L, "Priya", "priya@gmail.com")
        );
    }

    // 1. Search tests

    @Test
    void shouldSearchCustomers() {
        when(customerRepository.search("Astha"))
                .thenReturn(List.of(customers.get(0)));

        var result = customerService.searchCustomers("Astha");

        assertEquals(1, result.size());
        assertEquals("Astha", result.get(0).getName());
        verify(customerRepository).search("Astha");
    }

    @Test
    void shouldSearchCustomersByEmail() {
        when(customerRepository.search("rahul@gmail.com"))
                .thenReturn(List.of(customers.get(1)));

        var result = customerService.searchCustomers("rahul@gmail.com");

        assertEquals(1, result.size());
        assertEquals("Rahul", result.get(0).getName());
    }

    @Test
    void shouldReturnEmptyListWhenSearchHasNoMatch() {
        when(customerRepository.search("Unknown"))
                .thenReturn(List.of());

        var result = customerService.searchCustomers("Unknown");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnMultipleSearchMatches() {
        when(customerRepository.search("gmail"))
                .thenReturn(customers);

        var result = customerService.searchCustomers("gmail");

        assertEquals(3, result.size());
    }

    // 2. Pagination tests

    @Test
    void shouldReturnCustomersPage() {
        when(customerRepository.findPage(0, 2))
                .thenReturn(customers.subList(0, 2));

        var result = customerService.getCustomersPage(0, 2);

        assertEquals(2, result.size());
        verify(customerRepository).findPage(0, 2);
    }

    @Test
    void shouldRejectNegativePageNumber() {
        assertThrows(
                IllegalArgumentException.class,
                () -> customerService.getCustomersPage(-1, 2)
        );

        verifyNoInteractions(customerRepository);
    }

    @Test
    void shouldRejectZeroPageSize() {
        assertThrows(
                IllegalArgumentException.class,
                () -> customerService.getCustomersPage(0, 0)
        );

        verifyNoInteractions(customerRepository);
    }

    // 3. Get customer tests

    @Test
    void shouldReturnAllCustomers() {
        when(customerRepository.findAll()).thenReturn(customers);

        List<CustomerResponse> result = customerService.getAllCustomers();

        assertEquals(3, result.size());
        assertEquals("Astha", result.get(0).getName());
        assertEquals("Rahul", result.get(1).getName());
        assertEquals("Priya", result.get(2).getName());
    }

    @Test
    void shouldReturnEmptyListWhenNoCustomersExist() {
        when(customerRepository.findAll()).thenReturn(List.of());

        var result = customerService.getAllCustomers();

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnCustomerById() {
        when(customerRepository.findById(1L))
                .thenReturn(customers.get(0));

        CustomerResponse result = customerService.getCustomerById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Astha", result.getName());
        assertEquals("astha@gmail.com", result.getEmail());
    }

    @Test
    void shouldThrowExceptionWhenCustomerNotFound() {
        when(customerRepository.findById(999L)).thenReturn(null);

        assertThrows(
                ResourceNotFoundException.class,
                () -> customerService.getCustomerById(999L)
        );
    }

    // 4. Create customer test

    @Test
    void shouldCreateCustomer() {
        CustomerRequest request =
                new CustomerRequest("New Customer", "new@gmail.com");

        when(customerRepository.save(any(Customer.class)))
                .thenAnswer(invocation -> {
                    Customer customer = invocation.getArgument(0);
                    customer.setId(4L);
                    return customer;
                });

        CustomerResponse result = customerService.createCustomer(request);

        assertEquals(4L, result.getId());
        assertEquals("New Customer", result.getName());
        assertEquals("new@gmail.com", result.getEmail());

        ArgumentCaptor<Customer> captor =
                ArgumentCaptor.forClass(Customer.class);

        verify(customerRepository).save(captor.capture());

        assertEquals("New Customer", captor.getValue().getName());
        assertEquals("new@gmail.com", captor.getValue().getEmail());
    }

    // 5. Update customer tests

    @Test
    void shouldUpdateCustomer() {
        Customer existingCustomer = customers.get(0);

        when(customerRepository.findById(1L))
                .thenReturn(existingCustomer);

        CustomerRequest request =
                new CustomerRequest("Updated Astha", "updated@gmail.com");

        CustomerResponse result =
                customerService.updateCustomer(1L, request);

        assertEquals("Updated Astha", result.getName());
        assertEquals("updated@gmail.com", result.getEmail());

        assertEquals("Updated Astha", existingCustomer.getName());
        assertEquals("updated@gmail.com", existingCustomer.getEmail());
    }

    @Test
    void shouldThrowExceptionWhenUpdatingMissingCustomer() {
        when(customerRepository.findById(999L)).thenReturn(null);

        CustomerRequest request =
                new CustomerRequest("Updated", "updated@gmail.com");

        assertThrows(
                ResourceNotFoundException.class,
                () -> customerService.updateCustomer(999L, request)
        );
    }

    // 6. Delete customer tests

    @Test
    void shouldDeleteCustomer() {
        Customer customer = customers.get(0);

        when(customerRepository.findById(1L)).thenReturn(customer);

        boolean result = customerService.deleteCustomerById(1L);

        assertTrue(result);
        verify(customerRepository).delete(customer);
    }

    @Test
    void shouldThrowExceptionWhenDeletingMissingCustomer() {
        when(customerRepository.findById(999L)).thenReturn(null);

        assertThrows(
                ResourceNotFoundException.class,
                () -> customerService.deleteCustomerById(999L)
        );

        verify(customerRepository, never()).delete(any(Customer.class));
    }
}
