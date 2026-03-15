package ru.promo.rx.example;

import ru.promo.rx.core.Observable;
import ru.promo.rx.core.Observer;
import ru.promo.rx.scheduler.IOThreadScheduler;
import ru.promo.rx.scheduler.SingleThreadScheduler;

public class Main {

    public static void main(String[] args) {

        Observable<Integer> observable = Observable.create(observer -> {

            for (int i = 1; i <= 5; i++) {
                observer.onNext(i);
            }

            observer.onComplete();
        });

        observable
                .map(x -> x * 10)
                .filter(x -> x > 20)
                .subscribeOn(new IOThreadScheduler())
                .observeOn(new SingleThreadScheduler())
                .subscribe(new Observer<Integer>() {

                    @Override
                    public void onNext(Integer item) {
                        System.out.println("Received: " + item);
                    }

                    @Override
                    public void onError(Throwable t) {
                        t.printStackTrace();
                    }

                    @Override
                    public void onComplete() {
                        System.out.println("Completed");
                    }
                });
    }
}