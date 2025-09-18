package thread.prodcon.executor;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class BoundedBuffer {

    private final BlockingQueue<Integer> buffer;

    public BoundedBuffer(int capacity) {
        this.buffer = new ArrayBlockingQueue<>(capacity);
    }

    public void produce(Integer item) {
        this.buffer.add(item);
    }

    public Integer consume() {
        return this.buffer.remove();
    }

    public int size() {
        return this.buffer.size();
    }
}
