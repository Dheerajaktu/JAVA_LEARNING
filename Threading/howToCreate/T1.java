//By extending Thread class//
class MyThread extends Thread {
    public void run() {
        System.out.println("My Thread 1 Started --> "+ Thread.currentThread().getName());
    }
}

public class T1 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}