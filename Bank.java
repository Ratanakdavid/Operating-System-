import java.util.Random;

public class Bank {
    private double balance;
    private final Random random;
    
    public Bank() {
        this.balance = 100.0; // Initial balance
        this.random = new Random();
    }
    
    // Synchronized deposit method
    public synchronized void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(Thread.currentThread().getName() + 
                " deposited $" + amount + " | New Balance: $" + balance);
        }
    }
    
    // Synchronized withdraw method
    public synchronized boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + 
                " withdrew $" + amount + " | New Balance: $" + balance);
            return true;
        } else {
            System.out.println(Thread.currentThread().getName() + 
                " failed to withdraw $" + amount + " | Insufficient funds! Balance: $" + balance);
            return false;
        }
    }
    
    // Synchronized method to check balance
    public synchronized double getBalance() {
        return balance;
    }
    
    // Synchronized method to transfer between accounts (simulate)
    public synchronized void transfer(double amount) {
        System.out.println(Thread.currentThread().getName() + 
            " initiated transfer of $" + amount);
        // Simulate transfer logic
        if (balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + 
                " transfer successful | Balance: $" + balance);
        } else {
            System.out.println(Thread.currentThread().getName() + 
                " transfer failed | Insufficient funds!");
        }
    }
    
    // Run method that performs random transactions
    public void run() {
        System.out.println(Thread.currentThread().getName() + " started");
        
        // Perform 5 random transactions
        for (int i = 0; i < 5; i++) {
            int operation = random.nextInt(4); // 0: deposit, 1: withdraw, 2: check balance, 3: transfer
            double amount = random.nextDouble() * 100 + 10; // Random amount between 10-110
            
            switch (operation) {
                case 0:
                    deposit(amount);
                    break;
                case 1:
                    withdraw(amount);
                    break;
                case 2:
                    System.out.println(Thread.currentThread().getName() + 
                        " checked balance: $" + getBalance());
                    break;
                case 3:
                    transfer(amount);
                    break;
            }
            
            // Simulate some processing time
            try {
                Thread.sleep(random.nextInt(500) + 100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println(Thread.currentThread().getName() + " finished");
    }
}
