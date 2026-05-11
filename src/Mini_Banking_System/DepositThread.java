package Mini_Banking_System;

public class DepositThread extends Thread {
    private Account account;

    public DepositThread(Account account) {
        this.account = account;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            account.deposit(100);
            FileManager.logTransaction("Deposit: 100");
        }
    }
}
