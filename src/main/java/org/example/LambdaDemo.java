package org.example;

import java.util.function.*;

public class LambdaDemo {

    // 1
    public static final ToIntFunction<String> STRING_LENGTH = String::length;

    // 2
    public static final Function<String, Character> FIRST_CHAR = s ->
            (s == null || s.isEmpty()) ? null : s.charAt(0);

    // 3
    public static final Predicate<String> NO_SPACES = s -> !s.contains(" ");

    // 4
    public static final ToIntFunction<String> WORD_COUNT_BY_COMMA = s -> {
        if (s == null || s.trim().isEmpty()) {
            throw new NullPointerException("Cannot null");
        }
        return s.split(",").length;
    };

    // 5
    public static final ToIntFunction<Human> GET_AGE = Human::getAge;

    // 6
    public static final BiPredicate<Human, Human> SAME_LAST_NAME =
            (h1, h2) -> h1.getLastName().equals(h2.getLastName());

    // 7
    public static final Function<Human, String> FULL_NAME = h -> {
        String result = h.getLastName() + " " + h.getFirstName();
        if (h.getPatronymic() != null && !h.getPatronymic().isEmpty()) {
            result += " " + h.getPatronymic();
        }
        return result;
    };

    // 8
    public static final UnaryOperator<Human> INCREASE_AGE = h -> {
        Human newHuman = new Human(
                h.getLastName(),
                h.getFirstName(),
                h.getPatronymic(),
                h.getAge() + 1,
                h.getGender()
        );
        return newHuman;
    };

    // 9
    public static final TriPredicate<Human, Human, Human, Integer> ALL_YOUNGER_THAN =
            (h1, h2, h3, maxAge) ->
                    h1.getAge() < maxAge && h2.getAge() < maxAge && h3.getAge() < maxAge;

    // Вспомогательный функциональный интерфейс для 3 параметров
    @FunctionalInterface
    public interface TriPredicate<A, B, C, D> {
        boolean test(A a, B b, C c, D d);
    }
}