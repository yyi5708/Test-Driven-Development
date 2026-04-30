package edu.rit.swen352.tdd.hard;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for the {@link MyList} component.
 */
class MyListTest {
    @Test
    @DisplayName("create a MyList")
    void constructor() {
        MyList<String> list = new MyList<>("a", "b", "c");
        assertNotNull(list);
    }

    @Test
    @DisplayName("create MyList with null element")
    void constructorNullElement() {
        assertThrows(IllegalArgumentException.class, () -> new MyList<>("a", null, "c"));
    }

    @Test 
    @DisplayName("isEmpty on an empty MyList")
    void isEmpty() {
        MyList<String> list = new MyList<>();
        assertTrue(list.isEmpty());
    }

    @Test
    @DisplayName("isEmpty on a non-empty MyList")
    void isNotEmpty() {
        MyList<String> list = new MyList<>("a", "b", "c");
        assertFalse(list.isEmpty());
    }

    @Test
    @DisplayName("size of an empty MyList")
    void sizeEmpty() {
        MyList<String> list = new MyList<>();
        assertEquals(0, list.size());
    }

    @Test
    @DisplayName("size of a non-empty MyList")
    void sizeNonEmpty() {
        MyList<String> list = new MyList<>("a", "b", "c");
        assertEquals(3, list.size());
    }

    @Test
    @DisplayName("get element at valid index")
    void getValidIndex() {
        MyList<String> list = new MyList<>("a", "b", "c");
        assertEquals("a", list.get(0));
        assertEquals("b", list.get(1));
        assertEquals("c", list.get(2));
    }

    @Test
    @DisplayName("get element at invalid index")
    void getInvalidIndex() {
        MyList<String> list = new MyList<>("a", "b", "c");
        assertThrows(java.util.NoSuchElementException.class, () -> list.get(-1));
        assertThrows(java.util.NoSuchElementException.class, () -> list.get(3));
    }

    @Test
    @DisplayName("add an element to MyList")
    void add() {
        MyList<String> list = new MyList<>("a", "b", "c");
        list.add("d");
        assertEquals(4, list.size());
        assertEquals("d", list.get(3));
    }

    @Test
    @DisplayName("add null element to MyList")
    void addNull() {
        MyList<String> list = new MyList<>("a", "b", "c");
        assertThrows(IllegalArgumentException.class, () -> list.add(null));
    }

    

    @Test
    @DisplayName("remove element at valid index")
    void removeValidIndex() {
        MyList<String> list = new MyList<>("a", "b", "c");
        list.remove(1);
        assertEquals(2, list.size());
        assertEquals("a", list.get(0));
        assertEquals("c", list.get(1));
    }

    @Test
    @DisplayName("remove element at invalid index")
    void removeInvalidIndex() {
        MyList<String> list = new MyList<>("a", "b", "c");
        assertThrows(java.util.NoSuchElementException.class, () -> list.remove(-1));
        assertThrows(java.util.NoSuchElementException.class, () -> list.remove(3));
    }

    @Test
    @DisplayName("remove element from an empty MyList")
    void removeFromEmpty() {
        MyList<String> list = new MyList<>();
        assertThrows(java.util.NoSuchElementException.class, () -> list.remove(0));
    }

    @Test   
    @DisplayName("foreach loop on MyList")
    void forEach() {
        MyList<String> list = new MyList<>("a", "b", "c");
        StringBuilder result = new StringBuilder();
        list.forEach(s -> result.append(s));
        assertEquals("abc", result.toString());
    }

}
