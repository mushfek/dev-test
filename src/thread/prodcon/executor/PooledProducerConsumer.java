package thread.prodcon.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class PooledProducerConsumer {

    public PooledProducerConsumer() {
    }

    public void simulate() throws InterruptedException {
        BoundedBuffer buffer = new BoundedBuffer(3);

        Producer producer1 = new Producer(2, buffer);
        Producer producer2 = new Producer(2, buffer);

        ExecutorService producerPool = Executors.newFixedThreadPool(2);
        producerPool.submit(producer1);
        producerPool.submit(producer2);

        Consumer consumer1 = new Consumer(2, buffer);
        Consumer consumer2 = new Consumer(1, buffer);

        ExecutorService consumerPool = Executors.newFixedThreadPool(2);
        consumerPool.submit(consumer1);
        consumerPool.submit(consumer2);

        producerPool.shutdown();
        consumerPool.shutdown();

        producerPool.awaitTermination(5, TimeUnit.SECONDS);
        consumerPool.awaitTermination(5, TimeUnit.SECONDS);
    }
}
