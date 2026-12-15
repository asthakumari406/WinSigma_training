
package com.training.customertransaction;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class CustomerService {

    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;

    public CustomerService(CustomerRepository customerRepository,
                           TransactionRepository transactionRepository) {
        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
    }

    public void registerCustomer(Customer customer) {
        if (customerRepository.existsById(customer.getCustomerId())) {
            throw new IllegalArgumentException("Customer already exists");
        }

        customerRepository.save(customer);
    }

    public Optional<Customer> getCustomer(String customerId) {
        return customerRepository.findById(customerId);
    }

    public Map<String, Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public void deposit(String customerId, BigDecimal amount) {
        Customer customer = findCustomer(customerId);
        validateAmount(amount);

        customer.setBalance(customer.getBalance().add(amount));

        saveTransaction(customerId, "DEPOSIT", amount);
    }

    public void withdraw(String customerId, BigDecimal amount) {
        Customer customer = findCustomer(customerId);
        validateAmount(amount);

        if (customer.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        customer.setBalance(customer.getBalance().subtract(amount));

        saveTransaction(customerId, "WITHDRAWAL", amount);
    }

    private Customer findCustomer(String customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero");
        }
    }

    private void saveTransaction(String customerId, String type,
                                 BigDecimal amount) {

        Transaction transaction = new Transaction(
                UUID.randomUUID().toString(),
                customerId,
                type,
                amount,
                LocalDateTime.now()
        );

        transactionRepository.save(transaction);
    }
}
