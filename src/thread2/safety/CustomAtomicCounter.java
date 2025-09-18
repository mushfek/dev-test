package thread2.safety;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class CustomAtomicCounter {

    private AtomicInteger counter = new AtomicInteger(0);

    public int incrementAndGet() {
        return counter.incrementAndGet();
    }

    public int get() {
        return counter.get();
    }
}
