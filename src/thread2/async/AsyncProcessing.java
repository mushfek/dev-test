package thread2.async;

import common.Simulation;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AsyncProcessing implements Simulation {

    ExecutorService pool = Executors.newFixedThreadPool(2);

    @Override
    public void simulate() {
        CompletableFuture<String> task1 = CompletableFuture.supplyAsync(() -> {
            try {
                System.out.println("Completing task 1...");
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            return "Hello";
        }, pool);

        CompletableFuture<String> task2 = CompletableFuture.supplyAsync(() -> {
            try {
                System.out.println("Completing task 2...");
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            return "World";
        }, pool);

        CompletableFuture<String> combined = task1
                .thenCombine(task2, (res1, res2) -> res1 + " " + res2);

        combined.thenAccept(System.out::println);

        combined.join();

        pool.shutdown();
    }
}
