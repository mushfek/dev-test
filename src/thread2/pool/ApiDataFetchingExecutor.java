package thread2.pool;

import common.Simulation;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class ApiDataFetchingExecutor implements Simulation {

    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    @Override
    public void simulate() {
        fetchConcurrent();
    }

    private void fetchConcurrent() {
        CountDownLatch latch = new CountDownLatch(2);

        executor.submit(() -> {
            try {
                System.out.println("Fetching data from API-1");
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Failed to fetch data from API-1");
            } finally {
                latch.countDown();
            }
        });

        executor.submit(() -> {
            try {
                System.out.println("Fetching data from API-2");
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Failed to fetch data from API-2");
            } finally {
                latch.countDown();
            }
        });

        executor.submit(() -> {
            try {
                latch.await();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println("Data fetching complete for both!");

            System.out.println("Data saved!");
        });

        executor.shutdown();
    }
}
