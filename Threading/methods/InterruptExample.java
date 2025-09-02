package Threading.methods;

public class InterruptExample {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("Working...");
            }
            System.out.println("Thread stopped!");
        });

        t.start();
        Thread.sleep(1000);
        t.interrupt(); // signals to stop
    }
}

// NOTEST

/*
 * Edge Cases:
 * 
 * If thread is in sleep()/wait() → InterruptedException is thrown.
 * 
 * If thread is just running → isInterrupted() returns true but thread keeps
 * running unless you check it.
 * 
 * Must cooperatively check interrupted status inside the thread logic.
 * 
 * ======= Interview Tips: =====
 * 
 * Q: "Does interrupt() kill a thread immediately?"
 * A: No. It just sets the flag or throws exception if blocked. Thread must
 * handle it.
 * 
 * Q: "What’s the difference between stop() and interrupt()?"
 * A: stop() is unsafe (deprecated), interrupt() is safe cooperative mechanism.
 * 
 */