package ru.promo.rx.scheduler;

/**
 * Scheduler управляет выполнением задач в потоках.
 */
public interface Scheduler {

    void execute(Runnable task);
}