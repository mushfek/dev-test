package thread.prodcon.simple;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class BoundedBuffer<E> {

    private final Queue<E> queue;
    private final int capacity;

    public BoundedBuffer(int capacity) {
        this.queue = new LinkedList<>();
        this.capacity = capacity;
    }

    public synchronized void produce(E element) throws InterruptedException {
        while (this.queue.size() == this.capacity) {
            System.out.println("Buffer is full, waiting...");
            wait();
        }

        this.queue.offer(element);
        System.out.println("Produced: " + element + " Buffer=(" + this.queue.size() + "/" + this.capacity + ")");

        notifyAll();
    }

    public synchronized E consume() throws InterruptedException {
        while (this.queue.isEmpty()) {
            System.out.println("Buffer is empty, waiting...");
            wait();
        }

        E element = this.queue.poll();
        System.out.println("Consumed: " + element + " Buffer=(" + this.queue.size() + "/" + this.capacity + ")");

        notifyAll();

        return element;
    }
}
