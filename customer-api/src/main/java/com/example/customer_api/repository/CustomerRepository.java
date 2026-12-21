package com.example.customer_api.repository;

import com.example.customer_api.model.Customer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CustomerRepository {

    private final List<Customer> customers = new ArrayList<>();

    // Automatically generates unique customer IDs
    private final AtomicLong idGenerator = new AtomicLong(0);

    public List<Customer> findAll() {
        return new ArrayList<>(customers);
    }

    public Customer findById(Long id) {
        return customers.stream()
                .filter(customer -> customer.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Customer save(Customer customer) {

        if (customer.getId() == null) {
            customer.setId(idGenerator.incrementAndGet());
        }

        customers.add(customer);
        return customer;
    }

    public void delete(Customer customer) {
        customers.remove(customer);
    }

    // Search customers by name or email
    public List<Customer> search(String keyword) {

        String searchKeyword = keyword.toLowerCase().trim();

        return customers.stream()
                .filter(customer ->
                        customer.getName().toLowerCase().contains(searchKeyword)
                        || customer.getEmail().toLowerCase().contains(searchKeyword))
                .sorted(Comparator.comparing(Customer::getId))
                .toList();
    }

    // Return a specific page of customers
    public List<Customer> findPage(int page, int size) {

        return customers.stream()
                .sorted(Comparator.comparing(Customer::getId))
                .skip((long) page * size)
                .limit(size)
                .toList();
    }
}