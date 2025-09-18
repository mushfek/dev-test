package thread2.communication;

import common.Simulation;

public class FizzBuzz implements Simulation {

    private final Object lock = new Object();
    private boolean fizzTurn = true;

    private final Thread fizzPrinter = new Thread(() -> {
        synchronized (lock) {
            while (true) {
                try {
                    while (!fizzTurn) {
                        lock.wait();
                    }

                    Thread.sleep(500);
                    System.out.println("Fizz");
                    fizzTurn = false;

                    lock.notify();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    e.printStackTrace();
                }
            }
        }
    });

    private final Thread buzzPrinter = new Thread(() -> {
        synchronized (lock) {
            while (true) {
                try {
                    while (fizzTurn) {
                        lock.wait();
                    }

                    Thread.sleep(500);
                    System.out.println("Buzz");
                    fizzTurn = true;

                    lock.notify();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    e.printStackTrace();
                }
            }
        }
    });

    @Override
    public void simulate() {
        fizzPrinter.start();
        buzzPrinter.start();
    }
}
