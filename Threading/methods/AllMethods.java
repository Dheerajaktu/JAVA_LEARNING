package Threading.methods;

class Worker implements Runnable {
    public void run() {
        System.out.println("Work done by " + Thread.currentThread().getName());
    }
}

public class AllMethods {
    public static void main(String[] args) {
        Thread t1 = new Thread(new Worker(), "Worker-1");
        t1.start();// Will create new thread
        t1.run(); // Will not create new thread simply will invoke to current thread
    }
}
