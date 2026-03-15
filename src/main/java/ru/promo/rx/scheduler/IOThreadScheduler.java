package ru.promo.rx.scheduler;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Scheduler для IO операций.
 */
public class IOThreadScheduler implements Scheduler {

    private final ExecutorService executor =
            Executors.newCachedThreadPool();

    @Override
    public void execute(Runnable task) {
        executor.execute(task);
    }
}