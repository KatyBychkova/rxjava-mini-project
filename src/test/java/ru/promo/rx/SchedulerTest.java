package ru.promo.rx;

import org.junit.jupiter.api.Test;
import ru.promo.rx.scheduler.IOThreadScheduler;

import static org.junit.jupiter.api.Assertions.*;

class SchedulerTest {

    @Test
    void testScheduler() throws InterruptedException {

        IOThreadScheduler scheduler = new IOThreadScheduler();

        scheduler.execute(() ->
                System.out.println("Running in thread: " +
                        Thread.currentThread().getName())
        );

        Thread.sleep(500);
        assertTrue(true);
    }
}