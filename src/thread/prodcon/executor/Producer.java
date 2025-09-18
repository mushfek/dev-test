package thread.prodcon.executor;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class Producer implements Runnable {

    private int count;
    private final BoundedBuffer buffer;

    public Producer(int count, BoundedBuffer buffer) {
        this.count = count;
        this.buffer = buffer;
    }

    @Override
    public void run() {
        for (int i = 1; i < count; i++) {
            buffer.produce(i);
            System.out.println("Produced=" + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();

                e.printStackTrace();
            }
        }
    }
}
