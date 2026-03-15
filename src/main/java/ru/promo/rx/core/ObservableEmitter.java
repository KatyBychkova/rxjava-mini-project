package ru.promo.rx.core;

/**
 * ObservableEmitter используется внутри Observable.create().
 * Он позволяет отправлять элементы подписчикам.
 */
public interface ObservableEmitter<T> {

    void onNext(T item);

    void onError(Throwable t);

    void onComplete();
}