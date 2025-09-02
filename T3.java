//  Using Executor Framework (Thread Pools) ✅ (Best for production)

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class T3 {
    public static void main(String[] args) {
        ExecutorService excutor = Executors.newFixedThreadPool(20);
        excutor.submit(() -> {
            System.out.println("Thread is runnuing using Executor Framework--->>" + Thread.currentThread().getName());
        });
        excutor.shutdown();
    }
}

/*
 * 🔹 Why Executor Framework (Thread Pools) is considered the best practice in
 * production
 * 1. Manual Thread Creation is Expensive
 * 
 * If you do:
 * 
 * new Thread(() -> doWork()).start();
 * 
 * 
 * Every new Thread() creates a fresh OS-level thread.
 * 
 * Thread creation/destruction = heavyweight (memory + CPU).
 * 
 * In high-traffic systems (web servers, APIs, messaging), thousands of requests
 * → too many threads → OutOfMemoryError / context-switching overhead.
 * 
 * 👉 Solution: Thread Pools reuse a fixed set of threads.
 * 
 * 2. Better Resource Management
 * 
 * With Executors:
 * 
 * ExecutorService executor = Executors.newFixedThreadPool(10);
 * executor.submit(() -> doWork());
 * 
 * 
 * Instead of creating new threads every time, tasks are queued.
 * 
 * Only 10 threads are alive at once.
 * 
 * System resources are bounded and predictable.
 * 
 * Prevents thread explosion under load.
 * 
 * 3. Separation of Concerns
 * 
 * Runnable/Callable → what to do
 * 
 * ExecutorService → how to run it (thread management, scheduling, queuing)
 * 
 * This gives cleaner, maintainable code compared to juggling raw Thread
 * objects.
 * 
 * 4. Advanced Features Out-of-the-Box
 * 
 * Callable + Future → return results from tasks.
 * 
 * ScheduledExecutorService → run tasks after delay or periodically.
 * 
 * ForkJoinPool → optimized for divide-and-conquer parallelism.
 * 
 * Work-stealing pools → balance load across threads automatically.
 * 
 * Raw threads don’t give you this.
 * 
 * 5. Scalability & Production Safety
 * 
 * Imagine a web app:
 * 
 * With raw threads → 500 concurrent users = 500 new threads = system crash.
 * 
 * With a thread pool of size 50 → only 50 threads are active, rest of requests
 * are queued or rejected safely.
 * 
 * 👉 Executors give you back-pressure, timeouts, task cancellation — critical
 * in production.
 * 
 * 6. Cleaner Shutdown
 * 
 * Raw thread:
 * 
 * t1.interrupt(); // messy, not always safe
 * 
 * 
 * Executor framework:
 * 
 * executor.shutdown(); // graceful shutdown
 * executor.awaitTermination(10, TimeUnit.SECONDS);
 * 
 * 
 * More reliable cleanup.
 * 
 * ✅ Summary (Interview-Friendly)
 * 
 * Raw Thread/Runnable → good for learning/demos.
 * 
 * Thread subclass → discouraged (limits extensibility).
 * 
 * ExecutorService (Thread Pools) → best for production because it:
 * 
 * Reuses threads (performance + scalability).
 * 
 * Provides advanced control (scheduling, futures, cancellation).
 * 
 * Prevents resource exhaustion.
 * 
 * Gives cleaner lifecycle management.
 * 
 * 
 * 
 * 
 * 
 */