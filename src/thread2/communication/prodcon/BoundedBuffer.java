package thread2.communication.prodcon;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class BoundedBuffer {

    private final ReentrantLock lock = new ReentrantLock();

    private final Condition producer = lock.newCondition();
    private final Condition consumer = lock.newCondition();

    private final int capacity;
    private final Queue<Integer> queue;

    public BoundedBuffer(int capacity) {
        this.capacity = capacity;
        this.queue = new LinkedList<>();
    }

    public void produce(Integer val) {
        lock.lock();
        try {
            while (this.queue.size() == capacity) {
                System.out.println("Buffer is full waiting...");
                producer.await();
            }

            queue.add(val);
            consumer.signal();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }

    public Integer consume() {
        lock.lock();
        try {
            while (this.queue.isEmpty()) {
                System.out.println("Buffer is empty waiting...");
                consumer.await();
            }

            Integer value = this.queue.poll();
            producer.signal();

            return value;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        } finally {
            lock.unlock();
        }

        return null;
    }
}
