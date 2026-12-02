package lesson7;

import java.math.BigDecimal;

public class BankAccount {

    private static int counter = 0;

    private final int accountNumber;
    private BigDecimal balance;

    public BankAccount(BigDecimal initialBalance) {
        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be less than 0");
        }
        this.accountNumber = counter++;
        this.balance = initialBalance;
    }

    public BigDecimal getBalance() {
        return balance;
    }


    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance.add(BigDecimal.valueOf(amount));
        } else {
            throw new IllegalArgumentException("Deposit amount must be greater than 0");
        }
    }

    public void withdraw(double amount) {
        BigDecimal value = BigDecimal.valueOf(amount);
        if (value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than 0");
        }
        if (value.compareTo(balance) > 0) {
            throw new IllegalArgumentException("Insufficient funds for withdrawal");
        }
        balance = balance.subtract(value);
    }
}
