public class Main {
    
    public static void main(String[] args) {
        Bank bankInstance = new Bank();
        
        // Create threads
        Thread t1 = new Thread(() -> bankInstance.run(), "Thread1");
        Thread t2 = new Thread(() -> bankInstance.run(), "Thread2");
        Thread t3 = new Thread(() -> bankInstance.run(), "Thread3");
        
        // Start threads
        t1.start();
        t2.start();
        t3.start();
        
        // Wait for threads to complete
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
