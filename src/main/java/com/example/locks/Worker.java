package com.example.locks;

import java.util.List;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;

public abstract class Worker implements Runnable {

    protected final ResourceManager resourceManager;
    private final long iterationPeriodMillis;
    private final int minWorkSeconds;
    private final int maxWorkSeconds;
    private final Random random = new Random();

    public Worker(ResourceManager resourceManager,
        long iterationPeriodMillis,
        int minWorkSeconds,
        int maxWorkSeconds) {
        this.resourceManager = resourceManager;
        this.iterationPeriodMillis = iterationPeriodMillis;
        this.minWorkSeconds = minWorkSeconds;
        this.maxWorkSeconds = maxWorkSeconds;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {

            long start = System.currentTimeMillis();

            doIteration();

            long elapsed = System.currentTimeMillis() - start;
            long sleepTime = iterationPeriodMillis - elapsed;

            if (sleepTime > 0) {
                try {
                    Thread.sleep(sleepTime);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        System.out.println(Thread.currentThread().getName() + " stopped.");
    }

    private void doIteration() {

        List<ReentrantLock> locks = resourceManager.getLocks();
        int size = locks.size();

        int firstIndex = random.nextInt(size);
        int secondIndex = random.nextInt(size - 1);
        if (secondIndex == firstIndex) {
            secondIndex += 1;
        }

        ReentrantLock first = locks.get(firstIndex);
        ReentrantLock second = locks.get(secondIndex);

        if (!first.tryLock()) {
            System.out.println(Thread.currentThread().getName()
                + " failed to lock resource " + firstIndex);
            return;
        }

        boolean secondLocked = false;

        try {
            if (!second.tryLock()) {
                System.out.println(Thread.currentThread().getName()
                    + " failed to lock resource " + secondIndex
                    + ", releasing " + firstIndex);
                return;
            }

            secondLocked = true;

            int workTime = random.nextInt(maxWorkSeconds - minWorkSeconds + 1)
                + minWorkSeconds;

            System.out.println(Thread.currentThread().getName()
                + " locked resources "
                + firstIndex + " & " + secondIndex
                + " for " + workTime + " sec");

            Thread.sleep(workTime * 1000L);

        } catch (InterruptedException ignored) {
        } finally {
            if (secondLocked) {
                second.unlock();
                System.out.println(Thread.currentThread().getName()
                    + " unlocked " + secondIndex);
            }

            first.unlock();
            System.out.println(Thread.currentThread().getName()
                + " unlocked " + firstIndex);
        }
    }
}
