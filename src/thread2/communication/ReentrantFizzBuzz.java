package thread2.communication;

import common.Simulation;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantFizzBuzz implements Simulation {

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition condition = lock.newCondition();

    private boolean fizzTurn = true;

    Thread fizz = new Thread(() -> {
        lock.lock();
        try {
            while (true) {
                while (!fizzTurn) {
                    condition.await();
                }

                Thread.sleep(500);
                System.out.println("Fizz");
                fizzTurn = false;
                condition.signal();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    });

    Thread buzz = new Thread(() -> {
        lock.lock();
        try {
            while (true) {
                while (fizzTurn) {
                    condition.await();
                }

                Thread.sleep(500);
                System.out.println("Buzz");
                fizzTurn = true;
                condition.signal();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    });

    @Override
    public void simulate() {
        fizz.start();
        buzz.start();
    }
}
