package com.example.locks;

import org.junit.jupiter.api.Test;

public class WorkerTest {

    @Test
    void runWorkersForConfiguredTime() throws InterruptedException {

        int testDurationSeconds = 30;

        ResourceManager manager = new ResourceManager(5);

        Thread t1 = new Thread(new FirstWorker(manager), "FirstWorker");
        Thread t2 = new Thread(new SecondWorker(manager), "SecondWorker");

        t1.start();
        t2.start();

        Thread.sleep(testDurationSeconds * 1000L);

        t1.interrupt();
        t2.interrupt();

        t1.join();
        t2.join();

        System.out.println("Test finished after "
            + testDurationSeconds + " seconds.");
    }
}
