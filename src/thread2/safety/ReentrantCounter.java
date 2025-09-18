package thread2.safety;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantCounter {

    private int counter;
    private final ReentrantLock lock = new ReentrantLock();

    public ReentrantCounter() {
        this.counter = 0;
    }

    public int incrementAndGet() {
        lock.lock();

        try {
            return ++counter;
        } finally {
            lock.unlock();
        }
    }

    public int get() {
        lock.lock();

        try {
            return counter;
        } finally {
            lock.unlock();
        }
    }
}
