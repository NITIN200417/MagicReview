package main.java.review2;

class BankAccount {
    int accountNumber;
    int balance = 5000;

    BankAccount(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    void withdraw(int amount) {
        String name = Thread.currentThread().getName();

        System.out.println("[" + name + "] Attempting to withdraw ₹" + amount);

        if (balance >= amount) {
            System.out.println("[" + name + "] Current balance: ₹" + balance);

            try {
                Thread.sleep(100); // simulate delay
            } catch (InterruptedException e) {}

            balance -= amount;

            System.out.println("[" + name + "] Withdrawal successful. New balance: ₹" + balance);
        } else {
            System.out.println("[" + name + "] Insufficient balance!");
        }
    }
}

public class SharedBankAccount {

    public static void main(String[] args) throws InterruptedException {

        BankAccount account = new BankAccount(12345);

        Thread t1 = new Thread(() -> account.withdraw(3000), "Customer-1");
        Thread t2 = new Thread(() -> account.withdraw(3000), "Customer-2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("\nFinal balance: ₹" + account.balance);
    }

}
