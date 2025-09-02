package Threading.methods;

public class SleepExample {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            try {
                System.out.println("Sleeping for 2 seconds...");
                Thread.sleep(2000);
                System.out.println("Awake after 2 seconds!");
            } catch (InterruptedException e) {
                System.out.println("Interrupted while sleeping!");
            }

        });
        t1.start();

    }

}

/*
 * NOTES
 * Edge Cases:
 * ------------------
 * Throws InterruptedException if another thread interrupts it during sleep.
 * 
 * Precision is not guaranteed (depends on OS scheduler).
 * 
 * Sleep does not release lock (unlike wait()).
 * 
 * Interview Tips:
 * 
 * Q: "Does sleep() release lock?"
 * A: No. This is a common confusion with wait().
 */
