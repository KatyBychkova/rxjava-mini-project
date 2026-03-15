package ru.promo.rx;

import org.junit.jupiter.api.Test;
import ru.promo.rx.core.Observable;
import ru.promo.rx.core.Observer;

import static org.junit.jupiter.api.Assertions.*;

class ObservableTest {

    @Test
    void testCreate() {

        Observable<Integer> observable =
                Observable.create(observer -> {

                    observer.onNext(1);
                    observer.onNext(2);
                    observer.onComplete();
                });

        observable.subscribe(new Observer<Integer>() {

            @Override
            public void onNext(Integer item) {
                assertTrue(item > 0);
            }

            @Override
            public void onError(Throwable t) {
                fail();
            }

            @Override
            public void onComplete() {

            }
        });
    }
}