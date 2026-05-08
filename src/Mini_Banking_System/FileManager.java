package Mini_Banking_System;

import java.io.*;

public class FileManager {

    public static void saveAccounts(Repository<Account> repo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("accounts.txt"))) {
            for (Account acc : repo.getAll()) {
                writer.write(acc.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Repository<Account> loadAccounts() {
        Repository<Account> repo = new Repository<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("accounts.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                repo.add(Account.fromFileString(line));
            }
        } catch (IOException e) {
            System.out.println("Fayl tapılmadı, yeni yaradılacaq.");
        }

        return repo;
    }

    public static void logTransaction(String text) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("transactions.txt", true))) {
            writer.write(text);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}