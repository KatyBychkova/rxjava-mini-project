package ru.promo.rx.core;

import ru.promo.rx.operators.FilterObservable;
import ru.promo.rx.operators.FlatMapObservable;
import ru.promo.rx.operators.MapObservable;
import ru.promo.rx.scheduler.Scheduler;

import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Observable представляет источник данных.
 * Он может отправлять элементы Observer.
 */
public class Observable<T> {

    /**
     * Функциональный интерфейс для создания Observable.
     */
    public interface OnSubscribe<T> {
        void subscribe(Observer<T> observer);
    }

    private final OnSubscribe<T> source;

    public Observable(OnSubscribe<T> source) {
        this.source = source;
    }

    /**
     * Создание Observable.
     */
    public static <T> Observable<T> create(OnSubscribe<T> source) {
        return new Observable<>(source);
    }

    /**
     * Подписка Observer на поток.
     */
    public void subscribe(Observer<T> observer) {
        source.subscribe(observer);
    }

    /**
     * Оператор map — преобразует элементы.
     */
    public <R> Observable<R> map(Function<T, R> mapper) {
        return new MapObservable<>(this, mapper);
    }

    /**
     * Оператор filter — фильтрует элементы.
     */
    public Observable<T> filter(Predicate<T> predicate) {
        return new FilterObservable<>(this, predicate);
    }

    /**
     * Оператор flatMap — превращает элемент в новый Observable.
     */
    public <R> Observable<R> flatMap(Function<T, Observable<R>> mapper) {
        return new FlatMapObservable<>(this, mapper);
    }

    /**
     * Подписка в указанном потоке.
     */
    public Observable<T> subscribeOn(Scheduler scheduler) {

        return Observable.create(observer ->
                scheduler.execute(() -> subscribe(observer))
        );
    }

    /**
     * Обработка элементов в указанном потоке.
     */
    public Observable<T> observeOn(Scheduler scheduler) {

        return Observable.create(observer ->

                subscribe(new Observer<T>() {

                    @Override
                    public void onNext(T item) {
                        scheduler.execute(() -> observer.onNext(item));
                    }

                    @Override
                    public void onError(Throwable t) {
                        scheduler.execute(() -> observer.onError(t));
                    }

                    @Override
                    public void onComplete() {
                        scheduler.execute(observer::onComplete);
                    }
                })
        );
    }
}