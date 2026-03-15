package ru.promo.rx.disposable;

/**
 * Disposable позволяет отменить подписку.
 */
public interface Disposable {

    void dispose();

    boolean isDisposed();
}