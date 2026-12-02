package com.rabtech.business.util;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
public final class CollectionUtils {
    private CollectionUtils() {}
    public static <T> List<T> sort(List<T> items, Comparator<? super T> comparator) {
        return items.stream().sorted(comparator).collect(Collectors.toList());
    }
    public static <T> List<T> filter(List<T> items, Predicate<? super T> condition) {
        return items.stream().filter(condition).collect(Collectors.toList());
    }
}
