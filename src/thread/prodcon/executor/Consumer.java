package thread.prodcon.executor;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class Consumer implements Runnable {

    private int count;
    private final BoundedBuffer buffer;

    public Consumer(int count, BoundedBuffer buffer) {
        this.count = count;
        this.buffer = buffer;
    }

    @Override
    public void run() {
        for (int i = 1; i < count; i++) {
            Integer item = buffer.consume();
            System.out.println("Consumed=" + item);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();

                e.printStackTrace();
            }
        }
    }
}
