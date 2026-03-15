package ru.promo.rx.scheduler;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Scheduler с одним потоком.
 */
public class SingleThreadScheduler implements Scheduler {

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    public void execute(Runnable task) {
        executor.execute(task);
    }
}