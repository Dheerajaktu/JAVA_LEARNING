package Threading.methods;

public class JoinExample {
    public static void main(String[] args) throws InterruptedException {

        Thread worker = new Thread(() -> {
            for (int i = 0; i < 300; i++) {
                System.out.println("Worker Thread is running..." + i + Thread.currentThread().getName());
            }
        });

        worker.start();

        worker.join(); // main waits to join worker
        System.out.println("Main thread after worker completion");

    }
}

// NOTES

/*
 * Edge Cases:
 * 
 * Overloaded join(timeout) allows waiting for limited time.
 * 
 * If thread is already finished → join() returns immediately.
 * 
 * Deadlock possible if two threads call join() on each other.
 * 
 *  ===> Interview Tips: ==>>
 * 
 * Q: "Can join() cause deadlock?"
 * A: Yes, if two threads wait on each other cyclically.
 * 
 */