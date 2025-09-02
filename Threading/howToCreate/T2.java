//By implementing the Runnable interface ✅ (Most preferred)

class MyThread2 implements Runnable {
    public void run() {
        System.out.println("My Thread 2 is running --> " + Thread.currentThread().getName());
    }
}

public class T2 {
    public static void main(String[] args) {
        Thread t2 = new Thread(new MyThread2());
        t2.start();
    }
}