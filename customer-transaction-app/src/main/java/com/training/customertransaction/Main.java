
package com.training.customertransaction;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final CustomerRepository customerRepository =
            new CustomerRepository();

    private static final TransactionRepository transactionRepository =
            new TransactionRepository();

    private static final CustomerService customerService =
            new CustomerService(customerRepository, transactionRepository);

    private static final TransactionService transactionService =
            new TransactionService(transactionRepository);

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n======================================");
            System.out.println("       BANKING MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Add Customer");
            System.out.println("2. Check Balance");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. View Transaction History");
            System.out.println("6. Exit");
            System.out.println("======================================");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1" -> addCustomer();
                    case "2" -> checkBalance();
                    case "3" -> depositMoney();
                    case "4" -> withdrawMoney();
                    case "5" -> viewTransactionHistory();
                    case "6" -> {
                        System.out.println(
                                "Thank you for using the system!");
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println(
                        "Operation failed: " + e.getMessage());
            }
        }
    }

    private static void addCustomer() {
        System.out.println("\n--- ADD CUSTOMER ---");

        System.out.print("Customer ID: ");
        String id = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Opening Balance: ");
        BigDecimal balance = new BigDecimal(scanner.nextLine());

        Customer customer = new Customer(id, name, email, balance);

        customerService.registerCustomer(customer);

        System.out.println("Customer added successfully!");
    }

    private static void checkBalance() {
        System.out.println("\n--- CHECK BALANCE ---");

        System.out.print("Enter Customer ID: ");
        String id = scanner.nextLine();

        Customer customer = customerService.getCustomer(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));

        System.out.println("Customer Name: " + customer.getName());
        System.out.println("Available Balance: Rs. "
                + customer.getBalance().toPlainString());
    }

    private static void depositMoney() {
        System.out.println("\n--- DEPOSIT MONEY ---");

        System.out.print("Enter Customer ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Amount: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine());

        customerService.deposit(id, amount);

        System.out.println("Deposit successful!");
    }

    private static void withdrawMoney() {
        System.out.println("\n--- WITHDRAW MONEY ---");

        System.out.print("Enter Customer ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Amount: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine());

        customerService.withdraw(id, amount);

        System.out.println("Withdrawal successful!");
    }

    private static void viewTransactionHistory() {
        System.out.println("\n--- TRANSACTION HISTORY ---");

        System.out.print("Enter Customer ID: ");
        String id = scanner.nextLine();

        customerService.getCustomer(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));

        List<Transaction> transactions =
                transactionService.getCustomerTransactions(id);

        if (transactions.isEmpty()) {
            System.out.println(
                    "No transactions found for this customer.");
            return;
        }

        System.out.printf("%-15s %-15s %12s %-18s%n",
                "CUSTOMER ID", "TYPE", "AMOUNT", "DATE & TIME");

        System.out.println(
                "---------------------------------------------------------------");

        for (Transaction transaction : transactions) {
            System.out.printf("%-15s %-15s %12s %-18s%n",
                    transaction.customerId(),
                    transaction.type(),
                    "Rs. " + transaction.amount().toPlainString(),
                    transaction.timestamp().format(FORMATTER));
        }

        System.out.println(
                "---------------------------------------------------------------");
        System.out.println("Total transactions: " + transactions.size());
    }
}
