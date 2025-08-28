public class ThreadsDemo {
    public static void main(String[] args) {
        // Using Thread subclass
        Work w = new Work();
        w.setName("Thread1");

        Work w1 = new Work();
        w1.setName("Thread2");

        // Using Runnable implementation
        Works worksRunnable = new Works();
        Thread w3 = new Thread(worksRunnable); // Wrap Runnable in a Thread
        w3.setName("Thread3");

        // Start all threads
        w.start();
        w1.start();
        w3.start();
    }
}

// Thread subclass
class Work extends Thread {
    public void run() {
        for (int i = 0; i <= 10; i++) {
            System.out.println(Thread.currentThread().getName() + " - Work: " + i);
        }
    }
}

// Runnable implementation
class Works implements Runnable {
    public void run() {
        for (int i = 0; i <= 10; i++) {
            System.out.println(Thread.currentThread().getName() + " - Works: " + i);
        }
    }
}
