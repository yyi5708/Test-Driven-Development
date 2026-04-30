package edu.rit.swen352.tdd.easy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/**
 * Test suite for the {@link Counter} component.
 */
class CounterTest {
    @Test
    void testcounter(){
        Counter couts = new Counter();
    }

    @Test()
    @DisplayName("ctor: no-arg constructor")
    void ctor_1() {
    Counter CuT = new Counter();
    assertAll("group assertions",
        () -> assertNotNull(CuT, "the ctor should return a non-null object"),
        () -> assertEquals(0, CuT.getLower(), "lower is initialized to zero")
    );
    }

    @Test()
    @DisplayName("ctor: no-arg constructor")
    void ctor_2() {
    Counter CuT = new Counter();
    assertAll("group assertions",
        () -> assertNotNull(CuT, "the ctor should return a non-null object"),
        () -> assertEquals(Integer.MAX_VALUE, CuT.getUpper())
    );
    }

    @Test()
    @DisplayName("ctor: no-arg constructor")
    void ctor_3() {
    Counter CuT = new Counter();
    assertAll("group assertions",
        () -> assertNotNull(CuT, "the ctor should return a non-null object"),
        () -> assertEquals(0, CuT.getCount(), "Count state is initialized to 0")
    );
    }

    @Test
    @DisplayName("increment increases count")
    void increment_1() {
        Counter CuT = new Counter();
        CuT.increment();
        assertEquals(1, CuT.getCount());
    }
    @Test
    @DisplayName("decrement decreases count")
    void decrement_1() {
        Counter CuT = new Counter();
        CuT.increment();
        CuT.decrement();
        assertEquals(0, CuT.getCount());
    }

    @Test 
    void decrementAtLowerThrows() {
        Counter CuT = new Counter();
        assertThrows(IllegalStateException.class, CuT::decrement);
    }

    @Test
    @DisplayName("ctor: lower and upper bounds")
    void ctor_lowerUpper() {
        Counter CuT = new Counter(5, 10);
        assertAll(
            () -> assertEquals(5, CuT.getLower()),
            () -> assertEquals(10, CuT.getUpper()),
            () -> assertEquals(5, CuT.getCount())
        );
    }

    @Test
    void increment_atUpper_throws() {
        Counter CuT = new Counter(0, 0);
        assertThrows(IllegalStateException.class, CuT::increment);
    }

    @Test
    void ctorLower() {
        Counter CuT = new Counter(5);
        assertAll(
            () -> assertEquals(5, CuT.getLower()),
            () -> assertEquals(Integer.MAX_VALUE, CuT.getUpper()),
            () -> assertEquals(5, CuT.getCount())
        );
    }

    @Test
    void invalidBounds() {
        assertThrows(IllegalArgumentException.class,
                () -> new Counter(10, 5));
    }
}
