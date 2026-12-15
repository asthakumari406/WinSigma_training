
package com.training.customertransaction;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    private CustomerRepository customerRepository;
    private TransactionRepository transactionRepository;
    private CustomerService customerService;

    @BeforeEach
    void setUp() {
        customerRepository = new CustomerRepository();
        transactionRepository = new TransactionRepository();

        customerService = new CustomerService(
                customerRepository,
                transactionRepository
        );
    }

    @Test
    @DisplayName("Should register a new customer successfully")
    void shouldRegisterCustomer() {
        Customer customer = new Customer(
                "C101",
                "Astha",
                "astha@example.com",
                new BigDecimal("1000")
        );

        customerService.registerCustomer(customer);

        Customer savedCustomer = customerService
                .getCustomer("C101")
                .orElseThrow();

        assertEquals("Astha", savedCustomer.getName());
        assertEquals(
                new BigDecimal("1000"),
                savedCustomer.getBalance()
        );
    }

    @Test
    @DisplayName("Should reject duplicate customer registration")
    void shouldRejectDuplicateCustomer() {
        Customer firstCustomer = new Customer(
                "C101",
                "Astha",
                "astha@example.com",
                new BigDecimal("1000")
        );

        Customer duplicateCustomer = new Customer(
                "C101",
                "Another Name",
                "another@example.com",
                new BigDecimal("2000")
        );

        customerService.registerCustomer(firstCustomer);

        assertThrows(
                IllegalArgumentException.class,
                () -> customerService.registerCustomer(duplicateCustomer)
        );
    }

    @Test
    @DisplayName("Should increase balance after deposit")
    void shouldDepositMoney() {
        Customer customer = new Customer(
                "C102",
                "Rahul",
                "rahul@example.com",
                new BigDecimal("1000")
        );

        customerService.registerCustomer(customer);
        customerService.deposit("C102", new BigDecimal("500"));

        Customer updatedCustomer = customerService
                .getCustomer("C102")
                .orElseThrow();

        assertEquals(
                new BigDecimal("1500"),
                updatedCustomer.getBalance()
        );
    }

    @Test
    @DisplayName("Should decrease balance after withdrawal")
    void shouldWithdrawMoney() {
        Customer customer = new Customer(
                "C103",
                "Priya",
                "priya@example.com",
                new BigDecimal("1000")
        );

        customerService.registerCustomer(customer);
        customerService.withdraw("C103", new BigDecimal("300"));

        Customer updatedCustomer = customerService
                .getCustomer("C103")
                .orElseThrow();

        assertEquals(
                new BigDecimal("700"),
                updatedCustomer.getBalance()
        );
    }

    @Test
    @DisplayName("Should reject withdrawal with insufficient balance")
    void shouldRejectWithdrawalWithInsufficientBalance() {
        Customer customer = new Customer(
                "C104",
                "Neha",
                "neha@example.com",
                new BigDecimal("1000")
        );

        customerService.registerCustomer(customer);

        assertThrows(
                IllegalArgumentException.class,
                () -> customerService.withdraw(
                        "C104", new BigDecimal("1500"))
        );

        Customer updatedCustomer = customerService
                .getCustomer("C104")
                .orElseThrow();

        assertEquals(
                new BigDecimal("1000"),
                updatedCustomer.getBalance()
        );
    }

    @Test
    @DisplayName("Should reject zero and negative deposits")
    void shouldRejectInvalidDepositAmounts() {
        Customer customer = new Customer(
                "C105",
                "Aman",
                "aman@example.com",
                new BigDecimal("1000")
        );

        customerService.registerCustomer(customer);

        assertThrows(
                IllegalArgumentException.class,
                () -> customerService.deposit("C105", BigDecimal.ZERO)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> customerService.deposit(
                        "C105", new BigDecimal("-100"))
        );

        assertEquals(
                new BigDecimal("1000"),
                customerService.getCustomer("C105")
                        .orElseThrow().getBalance()
        );
    }

    @Test
    @DisplayName("Should reject zero and negative withdrawals")
    void shouldRejectInvalidWithdrawalAmounts() {
        Customer customer = new Customer(
                "C106",
                "Riya",
                "riya@example.com",
                new BigDecimal("1000")
        );

        customerService.registerCustomer(customer);

        assertThrows(
                IllegalArgumentException.class,
                () -> customerService.withdraw("C106", BigDecimal.ZERO)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> customerService.withdraw(
                        "C106", new BigDecimal("-100"))
        );

        assertEquals(
                new BigDecimal("1000"),
                customerService.getCustomer("C106")
                        .orElseThrow().getBalance()
        );
    }

    @Test
    @DisplayName("Should show only selected customer's transactions")
    void shouldShowOnlySelectedCustomerTransactions() {
        Customer customer1 = new Customer(
                "C201", "Asha", "asha@example.com",
                new BigDecimal("1000")
        );

        Customer customer2 = new Customer(
                "C202", "Ravi", "ravi@example.com",
                new BigDecimal("2000")
        );

        customerService.registerCustomer(customer1);
        customerService.registerCustomer(customer2);

        customerService.deposit("C201", new BigDecimal("200"));
        customerService.withdraw("C201", new BigDecimal("100"));
        customerService.deposit("C202", new BigDecimal("500"));

        TransactionService transactionService =
                new TransactionService(transactionRepository);

        List<Transaction> transactions =
                transactionService.getCustomerTransactions("C201");

        assertEquals(2, transactions.size());

        assertTrue(transactions.stream()
                .allMatch(transaction ->
                        transaction.customerId().equals("C201")));
    }
}
