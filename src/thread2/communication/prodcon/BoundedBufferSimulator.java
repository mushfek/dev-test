package thread2.communication.prodcon;

import common.Simulation;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class BoundedBufferSimulator implements Simulation {

    private BoundedBuffer buffer;

    public BoundedBufferSimulator(int size) {
        this.buffer = new BoundedBuffer(size);
    }

    @Override
    public void simulate() {
        Runnable producer = () -> {
            try {
                Thread.sleep(800);
                Integer val = new Random().nextInt();
                System.out.println("Produced=" + val);
                buffer.produce(val);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Runnable consumer = () -> {
            try {
                Thread.sleep(500);
                Integer val = buffer.consume();
                System.out.println("Consumed=" + val);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        while (true) {
            ExecutorService producerExecutor = Executors.newFixedThreadPool(3);
            for (int i = 1; i <= 3; i++) {
                producerExecutor.submit(producer);
            }

            ExecutorService consumerExecutor = Executors.newFixedThreadPool(2);
            for (int i = 1; i <= 2; i++) {
                consumerExecutor.submit(consumer);
            }
        }
    }
}
