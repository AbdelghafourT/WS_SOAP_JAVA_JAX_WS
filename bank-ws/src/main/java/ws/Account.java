package ws;

import java.util.Date;

public class Account {
    private int accountNumber;
    private double balance;
    private Date createdAt;

    public Account(){

    }
    public Account(int accountNumber, double balance, Date createdAt){
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.createdAt = createdAt;
    }
    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
