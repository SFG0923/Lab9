package org.example;

import java.util.function.*;

public class LambdaRunner {

    // Для 0 параметров
    public static <R> R run(Supplier<R> lambda) {
        if (lambda == null) {
            throw new IllegalArgumentException("Lambda cannot be null");
        }
        return lambda.get();
    }

    // Для 1 параметра
    public static <T, R> R run(Function<T, R> lambda, T param) {
        if (lambda == null) {
            throw new IllegalArgumentException("Lambda cannot be null");
        }
        return lambda.apply(param);
    }

    // Для 1 параметра с примитивным возвращаемым типом int
    public static <T> int runInt(ToIntFunction<T> lambda, T param) {
        if (lambda == null) {
            throw new IllegalArgumentException("Lambda cannot be null");
        }
        return lambda.applyAsInt(param);
    }

    // Для 1 параметра с boolean возвращаемым типом
    public static <T> boolean runBool(Predicate<T> lambda, T param) {
        if (lambda == null) {
            throw new IllegalArgumentException("Lambda cannot be null");
        }
        return lambda.test(param);
    }

    // Для 2 параметров
    public static <T, U> boolean runBool(BiPredicate<T, U> lambda, T param1, U param2) {
        if (lambda == null) {
            throw new IllegalArgumentException("Lambda cannot be null");
        }
        return lambda.test(param1, param2);
    }

    // Для 2 параметров с преобразованием
    public static <T, U, R> R run(BiFunction<T, U, R> lambda, T param1, U param2) {
        if (lambda == null) {
            throw new IllegalArgumentException("Lambda cannot be null");
        }
        return lambda.apply(param1, param2);
    }

    // Для TriPredicate
    public static <A, B, C, D> boolean runTriPredicate(
            LambdaDemo.TriPredicate<A, B, C, D> lambda,
            A param1, B param2, C param3, D param4) {
        if (lambda == null) {
            throw new IllegalArgumentException("Lambda cannot be null");
        }
        return lambda.test(param1, param2, param3, param4);
    }

    // Для UnaryOperator
    public static <T> T runUnary(UnaryOperator<T> lambda, T param) {
        if (lambda == null) {
            throw new IllegalArgumentException("Lambda cannot be null");
        }
        return lambda.apply(param);
    }
}