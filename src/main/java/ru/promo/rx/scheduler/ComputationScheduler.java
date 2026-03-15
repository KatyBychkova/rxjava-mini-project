package ru.promo.rx.scheduler;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Scheduler для вычислений CPU.
 */
public class ComputationScheduler implements Scheduler {

    private final ExecutorService executor =
            Executors.newFixedThreadPool(
                    Runtime.getRuntime().availableProcessors()
            );

    @Override
    public void execute(Runnable task) {
        executor.execute(task);
    }
}