package Mini_Banking_System;

public class Account {
    private String name;
    private String accountNumber;
    private double balance;

    public Account(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public synchronized void deposit(double amount) {
        balance += amount;
        System.out.println(amount + " əlavə olundu. Yeni balans: " + balance);
    }

    public synchronized void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println(amount + " çıxarıldı. Yeni balans: " + balance);
        } else {
            System.out.println("Balans kifayət deyil!");
        }
    }

    public String toFileString() {
        return name + "," + accountNumber + "," + balance;
    }

    public static Account fromFileString(String line) {
        String[] parts = line.split(",");
        return new Account(parts[0], parts[1], Double.parseDouble(parts[2]));
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}
