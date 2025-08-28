public class threadsdemo {
    public static void main(String args[]) {
        hi obj1 = new hi();
        hello obj2 = new hello();

        obj1.start();
        obj2.start();
    } 
}

class hi extends Thread {
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println("hi");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class hello extends Thread {//implements Runnable
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println("hello");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
