
package com.training.customertransaction;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CustomerRepository {

    private final Map<String, Customer> customers = new HashMap<>();

    public void save(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
    }

    public Optional<Customer> findById(String customerId) {
        return Optional.ofNullable(customers.get(customerId));
    }

    public boolean existsById(String customerId) {
        return customers.containsKey(customerId);
    }

    public Map<String, Customer> findAll() {
        return new HashMap<>(customers);
    }
}
