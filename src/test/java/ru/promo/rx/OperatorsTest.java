package ru.promo.rx;

import org.junit.jupiter.api.Test;
import ru.promo.rx.core.Observable;
import ru.promo.rx.core.Observer;

import static org.junit.jupiter.api.Assertions.*;

class OperatorsTest {

    @Test
    void testMapAndFilter() {

        Observable<Integer> observable =
                Observable.create(observer -> {

                    observer.onNext(1);
                    observer.onNext(2);
                    observer.onNext(3);
                    observer.onComplete();
                });

        observable
                .map(x -> x * 2)
                .filter(x -> x > 2)
                .subscribe(new Observer<Integer>() {

                    @Override
                    public void onNext(Integer item) {
                        assertTrue(item > 2);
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