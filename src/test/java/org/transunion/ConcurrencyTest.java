
package org.transunion;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConcurrencyTest {

    @Test
    void t5StartsAfterT1toT4Finish() throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(5);
        CountDownLatch doneLatch = new CountDownLatch(4); // T1..T4 will countDown
        List<String> events = Collections.synchronizedList(new ArrayList<>());

        Runnable worker = () -> {
            try {
                // Simulate work
                Thread.sleep(50);
                events.add(Thread.currentThread().getName() + " done");
            } catch (InterruptedException ignored) {}
            finally {
                doneLatch.countDown();
            }
        };

        // Submit T1..T4
        pool.submit(named("T1", worker));
        pool.submit(named("T2", worker));
        pool.submit(named("T3", worker));
        pool.submit(named("T4", worker));

        // T5 waits for all others
        pool.submit(named("T5", () -> {
            try {
                boolean ok = doneLatch.await(3, TimeUnit.SECONDS);
                assertTrue(ok, "T5 timed out waiting for T1..T4");
                events.add("T5 started");
            } catch (InterruptedException ignored) {}
        }));

        pool.shutdown();
        assertTrue(pool.awaitTermination(5, TimeUnit.SECONDS), "Executor did not terminate");

        // Verify T5 started AFTER all four 'done' events were recorded
        int t5Index = events.indexOf("T5 started");
        assertTrue(t5Index >= 4, "T5 should start after 4 workers. Events: " + events);
    }

    private static Runnable named(String name, Runnable r) {
        return () -> {
            Thread.currentThread().setName(name);
            r.run();
        };
    }
}
