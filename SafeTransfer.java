import java.util.concurrent.Semaphore;

class Account {
    int balance;
    Semaphore mutex = new Semaphore(1);

    Account(int balance) {
        this.balance = balance;
    }
}

class TransferSafe implements Runnable {
    private Account acc1;
    private Account acc2;
    private int amount;
    private int id;

    TransferSafe(Account acc1, Account acc2, int amount, int id) {
        this.acc1 = acc1;
        this.acc2 = acc2;
        this.amount = amount;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            acc1.mutex.acquire();
            acc2.mutex.acquire();

            System.out.println("Thread " + id + " transferring money");

            // Critical Section
            acc1.balance -= amount;
            acc2.balance += amount;

            acc2.mutex.release();
            acc1.mutex.release();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class SafeTransfer {
    public static void main(String[] args) {
        Account account1 = new Account(1000);
        Account account2 = new Account(1000);

        Thread t1 = new Thread(new TransferSafe(account1, account2, 100, 1));
        Thread t2 = new Thread(new TransferSafe(account1, account2, 200, 2));

        t1.start();
        t2.start();
    }
}
