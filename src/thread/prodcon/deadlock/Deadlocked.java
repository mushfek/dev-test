package thread.prodcon.deadlock;

/**
 * @author Mushfekur Rahman
 * @since 2025.7.0
 */
public class Deadlocked {

    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    public Deadlocked() {
    }

    public void simulateDeadlock() {

        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("T1 acquired lock 1");

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                }

                synchronized (lock2) {
                    System.out.println("T1 acquired lock 2");
                }
            }
        }, "T1");

        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("T2 acquired lock 2");

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                }

                synchronized (lock1) {
                    System.out.println("T2 acquired lock 1");
                }
            }
        }, "T2");

        thread1.start();
        thread2.start();
    }

    public void simulateDeadlock_fix() {

        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("T1 acquired lock 1");

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                }

                synchronized (lock2) {
                    System.out.println("T1 acquired lock 2");
                }
            }
        }, "T1");

        Thread thread2 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("T2 acquired lock 1");

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                }

                synchronized (lock2) {
                    System.out.println("T2 acquired lock 2");
                }
            }
        }, "T2");

        thread1.start();
        thread2.start();
    }
}
