package thread2.safety;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class ThreadSafeCounter {

    private int counter;

    public ThreadSafeCounter() {
        this.counter = 0;
    }

    public synchronized int incrementAndGet() {
        return ++counter;
    }

    public synchronized int get() {
        return counter;
    }
}
