
package com.training.customertransaction;

import java.math.*;

public class Customer {

    private String customerId;
    private String name;
    private String email;
    private BigDecimal balance;

    public Customer(String customerId, String name, String email,
                    BigDecimal balance) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.balance = balance;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId='" + customerId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", balance=" + balance +
                '}';
    }
}
