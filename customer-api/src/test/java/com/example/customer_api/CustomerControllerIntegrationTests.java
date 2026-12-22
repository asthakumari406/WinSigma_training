
package com.example.customer_api;

import com.example.customer_api.model.Customer;
import com.example.customer_api.repository.CustomerRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class CustomerControllerIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CustomerRepository customerRepository;

    // Clear existing customers before each test
    @BeforeEach
    void setUp() {
        customerRepository.findAll()
                .forEach(customerRepository::delete);
    }

    // 1. GET all customers
    @Test
    void shouldGetAllCustomers() throws Exception {

        customerRepository.save(
                new Customer(null, "Astha", "astha@gmail.com"));

        mockMvc.perform(get("/api/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].name").value("Astha"))
                .andExpect(jsonPath("$.data[0].email").value("astha@gmail.com"));
    }

    // 2. POST create customer
    @Test
    void shouldCreateCustomer() throws Exception {

        String requestBody = """
                {
                    "name": "Rahul",
                    "email": "rahul@gmail.com"
                }
                """;

        mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message")
                        .value("Customer created successfully"))
                .andExpect(jsonPath("$.data.id").isNotEmpty())
                .andExpect(jsonPath("$.data.name").value("Rahul"))
                .andExpect(jsonPath("$.data.email").value("rahul@gmail.com"));
    }

    // 3. GET customer by ID
    @Test
    void shouldGetCustomerById() throws Exception {

        Customer customer = customerRepository.save(
                new Customer(null, "Astha", "astha@gmail.com"));

        mockMvc.perform(get("/api/customers/" + customer.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.name").value("Astha"));
    }

    // 4. PUT update customer
    @Test
    void shouldUpdateCustomer() throws Exception {

        Customer customer = customerRepository.save(
                new Customer(null, "Astha", "astha@gmail.com"));

        String requestBody = """
                {
                    "name": "Updated Astha",
                    "email": "updated@gmail.com"
                }
                """;

        mockMvc.perform(put("/api/customers/" + customer.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.name").value("Updated Astha"))
                .andExpect(jsonPath("$.data.email").value("updated@gmail.com"));
    }

    // 5. DELETE customer
    @Test
    void shouldDeleteCustomer() throws Exception {

        Customer customer = customerRepository.save(
                new Customer(null, "Priya", "priya@gmail.com"));

        mockMvc.perform(delete("/api/customers/" + customer.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message")
                        .value("Customer deleted successfully"));

        // Verify customer is actually deleted
        org.junit.jupiter.api.Assertions.assertNull(
                customerRepository.findById(customer.getId()));
    }

    // 6. GET search customers
    @Test
    void shouldSearchCustomers() throws Exception {

        customerRepository.save(
                new Customer(null, "Astha", "astha@gmail.com"));

        mockMvc.perform(get("/api/customers/search")
                        .param("keyword", "Astha"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].name").value("Astha"));
    }

    // 7. GET customers with pagination
    @Test
    void shouldGetCustomersPage() throws Exception {

        customerRepository.save(
                new Customer(null, "Astha", "astha@gmail.com"));

        customerRepository.save(
                new Customer(null, "Rahul", "rahul@gmail.com"));

        mockMvc.perform(get("/api/customers/page")
                        .param("page", "0")
                        .param("size", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.length()").value(2));
    }

    // 8. GET customer that does not exist
    @Test
    void shouldReturn404WhenCustomerDoesNotExist() throws Exception {

        mockMvc.perform(get("/api/customers/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message")
                        .value("Customer not found with id: 999"));
    }

    // 9. POST with blank customer name
    @Test
    void shouldRejectCustomerWithBlankName() throws Exception {

        String requestBody = """
                {
                    "name": "",
                    "email": "valid@gmail.com"
                }
                """;

        mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.name")
                        .value("Name is required"));
    }

    // 10. POST with invalid email
    @Test
    void shouldRejectCustomerWithInvalidEmail() throws Exception {

        String requestBody = """
                {
                    "name": "Astha",
                    "email": "invalid-email"
                }
                """;

        mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors.email")
                        .value("Please enter a valid email address"));
    }
}
