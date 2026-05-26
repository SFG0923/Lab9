package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class StreamApiDemo extends LambdaDemo {

    // 1
    public static final java.util.function.Function<List<?>, List<?>> REMOVE_NULLS =
            list -> list.stream()
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());

    // 2
    public static final java.util.function.Function<Set<Integer>, Long> COUNT_POSITIVE =
            set -> set.stream()
                    .filter(n -> n > 0)
                    .count();

    // 3
    public static final java.util.function.Function<List<?>, List<?>> LAST_THREE =
            list -> {
                if (list == null) throw new IllegalArgumentException("List cannot be null");
                int size = list.size();
                if (size < 3) {
                    return new ArrayList<>(list);
                }
                return list.stream()
                        .skip(size - 3)
                        .collect(Collectors.toList());
            };

    // 4
    public static final java.util.function.Function<List<Integer>, Integer> FIRST_EVEN =
            list -> list.stream()
                    .filter(n -> n % 2 == 0)
                    .findFirst()
                    .orElse(null);

    // 5
    public static final java.util.function.Function<int[], List<Integer>> SQUARES_NO_DUPLICATES =
            array -> Arrays.stream(array)
                    .map(n -> n * n)
                    .distinct()
                    .boxed()
                    .collect(Collectors.toList());

    // 6
    public static final java.util.function.Function<List<String>, List<String>> NON_EMPTY_SORTED =
            list -> list.stream()
                    .filter(s -> s != null && !s.trim().isEmpty())
                    .sorted()
                    .collect(Collectors.toList());

    // 7
    public static final java.util.function.Function<Set<String>, List<String>> SET_TO_DESC_LIST =
            set -> set.stream()
                    .sorted(Comparator.reverseOrder())
                    .collect(Collectors.toList());

    // 8
    public static final java.util.function.Function<Set<Integer>, Integer> SUM_OF_SQUARES =
            set -> set.stream()
                    .mapToInt(n -> n * n)
                    .sum();

    // 9
    public static final java.util.function.Function<Collection<Human>, Optional<Integer>> MAX_AGE =
            collection -> collection.stream()
                    .map(Human::getAge)
                    .max(Integer::compareTo);

    // 10
    public static final java.util.function.Function<Collection<Human>, List<Human>> SORT_BY_GENDER_THEN_AGE =
            collection -> collection.stream()
                    .sorted(Comparator
                            .comparing(Human::getGender)
                            .thenComparing(Human::getAge))
                    .collect(Collectors.toList());
}