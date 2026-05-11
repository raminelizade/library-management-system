package Mini_Banking_System;

public class WithdrawThread extends Thread {
    private Account account;

    public WithdrawThread(Account account) {
        this.account = account;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            account.withdraw(50);
            FileManager.logTransaction("Withdraw: 50");
        }
    }
}