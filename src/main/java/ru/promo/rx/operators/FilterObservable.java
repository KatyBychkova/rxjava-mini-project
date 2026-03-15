package ru.promo.rx.operators;

import ru.promo.rx.core.Observable;
import ru.promo.rx.core.Observer;

import java.util.function.Predicate;

/**
 * Оператор filter — пропускает только элементы,
 * которые удовлетворяют условию.
 */
public class FilterObservable<T> extends Observable<T> {

    public FilterObservable(Observable<T> source, Predicate<T> predicate) {
        super(observer -> source.subscribe(new Observer<T>() {

            @Override
            public void onNext(T item) {
                if (predicate.test(item)) {
                    observer.onNext(item);
                }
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