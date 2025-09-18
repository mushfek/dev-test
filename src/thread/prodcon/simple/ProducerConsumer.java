package thread.prodcon.simple;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class ProducerConsumer {

    private final BoundedBuffer<Integer> buffer;

    public ProducerConsumer() {
        this.buffer = new BoundedBuffer<>(5);
    }

    public void simulate() {
        Producer producer1 = new Producer(this.buffer, 2);
        Consumer consumer1 = new Consumer(this.buffer, 3);

        Producer producer2 = new Producer(this.buffer, 7);
        Consumer consumer2 = new Consumer(this.buffer, 2);

        producer1.start();
        consumer1.start();
        producer2.start();
        consumer2.start();
    }
}
