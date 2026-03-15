# Мини‑реализация RxJava

Курсовой проект по дисциплине **«Многопоточное и асинхронное
программирование на Java»**.

Проект реализует упрощённую версию библиотеки **RxJava** и демонстрирует
основы реактивного программирования: работу с потоками данных, операторы
преобразования и управление потоками выполнения.

------------------------------------------------------------------------

## Основные компоненты

-   **Observable** --- источник потока данных\
-   **Observer** --- подписчик, получающий события\
-   **Disposable** --- управление подпиской\
-   **Operators** --- map, filter, flatMap\
-   **Schedulers** --- управление потоками выполнения

------------------------------------------------------------------------

## Структура проекта

    src
     ├── main/java/ru/promo/rx
     │   ├── core
     │   ├── operators
     │   ├── scheduler
     │   ├── disposable
     │   └── example
     └── test

------------------------------------------------------------------------

## Schedulers

-   **IOThreadScheduler** --- операции ввода‑вывода\
-   **ComputationScheduler** --- вычисления (CPU)\
-   **SingleThreadScheduler** --- выполнение в одном потоке

------------------------------------------------------------------------

## Пример использования

``` java
Observable.create(observer -> {
    observer.onNext(1);
    observer.onNext(2);
    observer.onComplete();
})
.map(x -> x * 10)
.filter(x -> x > 10)
.subscribe(new Observer<Integer>() {
    public void onNext(Integer item) {
        System.out.println(item);
    }
    public void onError(Throwable t) {}
    public void onComplete() {}
});
```

------------------------------------------------------------------------

## Тестирование

Unit‑тесты реализованы с использованием **JUnit 5**:

-   ObservableTest\
-   OperatorsTest\
-   SchedulerTest
