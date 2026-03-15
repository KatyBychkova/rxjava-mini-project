package ru.promo.rx.operators;

import ru.promo.rx.core.Observable;
import ru.promo.rx.core.Observer;

import java.util.function.Function;

/**
 * Оператор map — преобразует элементы потока.
 */
public class MapObservable<T, R> extends Observable<R> {

    public MapObservable(Observable<T> source, Function<T, R> mapper) {
        super(observer -> source.subscribe(new Observer<T>() {

            @Override
            public void onNext(T item) {
                observer.onNext(mapper.apply(item));
            }

            @Override
            public void onError(Throwable t) {
                observer.onError(t);
            }

            @Override
            public void onComplete() {
                observer.onComplete();
            }

        }));
    }
}