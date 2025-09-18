import common.Simulation;
import thread2.async.AsyncProcessing;
import thread2.communication.FizzBuzz;
import thread2.communication.ReentrantFizzBuzz;
import thread2.communication.prodcon.BoundedBufferSimulator;
import thread2.pool.ApiDataFetchingExecutor;

public class Main {

    public static void main(String[] args) {
        Simulation simulation = new AsyncProcessing();
        simulation.simulate();
    }
}