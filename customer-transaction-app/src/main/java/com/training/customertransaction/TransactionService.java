
package com.training.customertransaction;

import java.util.List;

public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public List<Transaction> getCustomerTransactions(String customerId) {
        return transactionRepository.findByCustomerId(customerId);
    }

    public List<Transaction> getTransactionsByType(String type) {
        return transactionRepository.findAll()
                .stream()
                .filter(transaction ->
                        transaction.type().equalsIgnoreCase(type))
                .toList();
    }
}
