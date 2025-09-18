package thread2.async;

import java.util.concurrent.CompletableFuture;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class FutureExample {

    public void simulate() {
        fetch(1)
                .handle((result, error) -> {
                    if (error != null) {
                        System.out.println("Error=" + error.getMessage());

                        return -1;
                    } else {
                        save(result);

                        return result;
                    }
                });

        fetch(2)
                .thenAccept(this::save)
                .exceptionally(throwable -> {
                    System.out.println("Received error=" + throwable.getMessage());

                    return null;
                });
    }

    public CompletableFuture<Integer> fetch(int param) {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }

//        if (param == 1) {
//            return CompletableFuture.completedFuture(param);
//        } else {
//            throw new RuntimeException("Failed to fetch!");
//        }

        return CompletableFuture.completedFuture(param);
    }

    public void save(Integer result) {
        if (result == 1) {
            System.out.println("Saved result=" + result);
        } else {
            throw new RuntimeException("Failed to save");
        }
    }
}
