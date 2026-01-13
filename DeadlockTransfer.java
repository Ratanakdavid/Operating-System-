import java.util.concurrent.Semaphore;

class Account {
    int balance;
    Semaphore mutex = new Semaphore(1);

    Account(int balance) {
        this.balance = balance;
    }
}

class TransferDeadlock implements Runnable {
    private Account from;
    private Account to;
    private int amount;
    private int id;

    TransferDeadlock(Account from, Account to, int amount, int id) {
        this.from = from;
        this.to = to;
        this.amount = amount;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            System.out.println("Thread " + id + " locking FROM account");
            from.mutex.acquire();

            Thread.sleep(1000); // force deadlock

            System.out.println("Thread " + id + " locking TO account");
            to.mutex.acquire(); // DEADLOCK HERE

            // Critical Section
            from.balance -= amount;
            to.balance += amount;

            to.mutex.release();
            from.mutex.release();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class DeadlockTransfer {
    public static void main(String[] args) {
        Account account1 = new Account(1000);
        Account account2 = new Account(1000);

        Thread t1 = new Thread(new TransferDeadlock(account1, account2, 100, 1));
        Thread t2 = new Thread(new TransferDeadlock(account2, account1, 200, 2));

        t1.start();
        t2.start();
    }
}
