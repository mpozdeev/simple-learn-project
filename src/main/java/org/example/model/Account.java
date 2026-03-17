package org.example.model;

import org.example.annotations.MyValue;

import java.util.Objects;

public class Account {

    @MyValue("acc.accountId")
    private String accountId;

    @MyValue("acc.ownerId")
    private String ownerId;

    private double balance;

    public Account() {}

    public Account(String accountId, String ownerId, double balance) {
        this.accountId = accountId;
        this.ownerId = ownerId;
        this.balance = balance;
    }

    public void printHello(){
        System.out.println("I'm Account - Hello from context!!!");
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountId='" + accountId + '\'' +
                ", ownerId='" + ownerId + '\'' +
                ", balance=" + balance +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Double.compare(balance, account.balance) == 0 && Objects.equals(accountId, account.accountId) && Objects.equals(ownerId, account.ownerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountId, ownerId, balance);
    }
}
