package thread.oddeven;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class OddEven {

    int counter = 1;

    private final Object lock = new Object();

    private final Thread oddThread;
    private final Thread evenThread;

    public OddEven() {
        this.oddThread = new Thread(() -> {
            synchronized (lock) {
                while (true) {
                    try {
                        if (counter % 2 != 0) {
                            System.out.println("Value=" + counter + ", Thread=" + Thread.currentThread().getName());
                            Thread.sleep(500);

                            counter++;

                            lock.notify();
                        } else {
                            lock.wait();
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        e.printStackTrace();
                    }
                }
            }
        }, "OddThread");

        this.evenThread = new Thread(() -> {
            synchronized (lock) {
                while (true) {
                    try {
                        if (counter % 2 == 0) {
                            System.out.println("Value=" + counter + ", Thread=" + Thread.currentThread().getName());
                            Thread.sleep(500);

                            counter++;

                            lock.notify();
                        } else {
                            lock.wait();
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        e.printStackTrace();
                    }
                }
            }
        }, "EvenThread");
    }

    public void simulate() {
        oddThread.start();
        evenThread.start();

        try {
            oddThread.join();
            evenThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            e.printStackTrace();
        }
    }
}
