package ru.promo.rx.operators;

import ru.promo.rx.core.Observable;
import ru.promo.rx.core.Observer;

import java.util.function.Function;

/**
 * Оператор flatMap — преобразует каждый элемент
 * в новый Observable и объединяет результаты.
 */
public class FlatMapObservable<T, R> extends Observable<R> {

    public FlatMapObservable(Observable<T> source, Function<T, Observable<R>> mapper) {

        super(observer -> source.subscribe(new Observer<T>() {

            @Override
            public void onNext(T item) {

                Observable<R> inner = mapper.apply(item);

                inner.subscribe(new Observer<R>() {

                    @Override
                    public void onNext(R value) {
                        observer.onNext(value);
                    }

                    @Override
                    public void onError(Throwable t) {
                        observer.onError(t);
                    }

                    @Override
                    public void onComplete() {
                    }
                });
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