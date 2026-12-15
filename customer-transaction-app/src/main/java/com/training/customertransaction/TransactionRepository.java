
package com.training.customertransaction;

import java.util.ArrayList;
import java.util.List;

public class TransactionRepository {

    private final List<Transaction> transactions = new ArrayList<>();

    public void save(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> findAll() {
        return new ArrayList<>(transactions);
    }

    public List<Transaction> findByCustomerId(String customerId) {
        return transactions.stream()
                .filter(transaction ->
                        transaction.customerId().equals(customerId))
                .toList();
    }
}
