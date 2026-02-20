class MyRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
    }
}

public class RunnableInterfaceDemo {
    public static void main(String[] args) {
        // Create an instance of the Runnable implementation
        MyRunnable myRunnable = new MyRunnable();
        
        // Create a Thread object and pass the Runnable instance to it
        Thread thread = new Thread(myRunnable);
        
        // Start the thread
        thread.start();
    }
}
