
package com.example.customer_api;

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

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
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

    @Test
    void shouldSearchCustomers() {
        when(customerRepository.search("Astha"))
                .thenReturn(List.of(customers.get(0)));

        var result = customerService.searchCustomers("Astha");

        assertEquals(1, result.size());
        verify(customerRepository).search("Astha");
    }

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

    @Test
    void shouldThrowExceptionWhenCustomerNotFound() {
        when(customerRepository.findById(999L))
                .thenReturn(null);

        assertThrows(
                ResourceNotFoundException.class,
                () -> customerService.getCustomerById(999L)
        );
    }
}
