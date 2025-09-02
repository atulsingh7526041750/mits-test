package org.transunion;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TryWithResourcesTest {

    /**
     * Any object declared in the try(...) header must implement AutoCloseable (or Closeable).
     *
     * At the end of the try block (whether it finishes normally or because of an exception), Java automatically calls close() on each resource.
     *
     * Resources are closed in reverse order of creation.
     *
     * If the try body throws an exception and a close() throws another exception, the close() exception is added as a suppressed exception to the original exception (accessible with getSuppressed()).
     *
     *
     */

    static class TestResource implements AutoCloseable {
        private final AtomicBoolean closed;
        TestResource(AtomicBoolean closed) { this.closed = closed; }
        @Override public void close() { closed.set(true); }
        boolean isClosed() { return closed.get(); }
    }

    @Test
    void resourceIsClosedAfterTry() {
        AtomicBoolean closed = new AtomicBoolean(false);
        try (TestResource r = new TestResource(closed)) {
            assertFalse(r.isClosed(), "Resource should be open inside try");
        }
        assertTrue(closed.get(), "Resource must be closed after try-with-resources");
    }

}
