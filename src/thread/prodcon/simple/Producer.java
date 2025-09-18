package thread.prodcon.simple;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class Producer extends Thread {

    private final BoundedBuffer<Integer> buffer;
    private final int counter;

    public Producer(BoundedBuffer<Integer> buffer,
                    int counter) {
        this.buffer = buffer;
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 1; i <= counter; i++) {
            try {
                this.buffer.produce(i);

                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();

                e.printStackTrace();
            }
        }
    }
}
