package Mini_Banking_System;

public class Main {
    public static void main(String[] args) {

        Repository<Account> repo = FileManager.loadAccounts();

        Account acc;

        if (repo.getAll().isEmpty()) {
            acc = new Account("Ramin", "12345", 1000);
            repo.add(acc);
        } else {
            acc = repo.getAll().get(0);
        }

        DepositThread t1 = new DepositThread(acc);
        WithdrawThread t2 = new WithdrawThread(acc);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        FileManager.saveAccounts(repo);
    }
}
