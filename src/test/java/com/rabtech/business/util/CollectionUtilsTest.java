package com.rabtech.business.util;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
class CollectionUtilsTest {
    @Test void sortsNumbers() {
        assertEquals(List.of(1, 2, 5, 8), CollectionUtils.sort(List.of(5, 2, 8, 1), Integer::compareTo));
    }
    @Test void filtersNumbers() {
        assertEquals(List.of(2, 4), CollectionUtils.filter(List.of(1, 2, 3, 4, 5), n -> n % 2 == 0));
    }
}
