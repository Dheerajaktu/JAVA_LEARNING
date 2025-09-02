package Threading.methods;

public class YieldExample {
    public static void main(String[] args) {
        Runnable task = () -> {
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName() + " - " + i);
                Thread.yield();
            }
        };
        new Thread(task, "T1").start();
        new Thread(task, "T2").start();
    }
}

// NOTES. //

/*
 * Edge Cases:
 * 
 * Sometimes ignored completely by scheduler.
 * 
 * Useful mostly for testing or when you want to give other threads chance.
 * 
 * =====>> Interview Tips: ===>>
 * 
 * Q: "Is yield() guaranteed to switch threads?"
 * A: No, it’s just a hint.
 * 
 */