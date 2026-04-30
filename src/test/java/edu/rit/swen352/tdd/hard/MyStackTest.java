package edu.rit.swen352.tdd.hard;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import java.util.NoSuchElementException;

class MyStackTest {

    @Test
    void testConstructorWithCapacity() {
        MyStack<Integer> stack = new MyStack<>(10);
        assertNotNull(stack);
    }

    @Test
    void testDefaultConstructor() {
        MyStack<Integer> stack = new MyStack<>();
        assertEquals(16, stack.getCapacity());
    }

    @Test
    void testConstructorRejectsNonPositiveCapacity() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> new MyStack<>(0)),
            () -> assertThrows(IllegalArgumentException.class, () -> new MyStack<>(-1))
        );
    }

    @Test
    void testNewStackIsEmpty() {
        MyStack<Integer> stack = new MyStack<>();
        assertTrue(stack.isEmpty());
    }

    @Test
    void testNewStackSizeIsZero() {
        MyStack<Integer> stack = new MyStack<>();
        assertEquals(0, stack.size());
    }

    @Test
    void testPushMakesStackNotEmpty() {
        MyStack<Integer> stack = new MyStack<>();
        stack.push(42);
        assertFalse(stack.isEmpty());
    }

    @Test
    void testSizeAfterPush() {
        MyStack<Integer> stack = new MyStack<>();
        stack.push(42);
        assertEquals(1, stack.size());
    }

    @Test
    void testPushOnFullStackThrows() {
        MyStack<Integer> stack = new MyStack<>(2);
        stack.push(1);
        stack.push(2);
        assertThrows(IllegalStateException.class, () -> stack.push(3));
    }

    @Test
    void testPopFromEmptyStackThrows() {
        MyStack<Integer> stack = new MyStack<>();
        assertThrows(NoSuchElementException.class, stack::pop);
    }

    @Test
    void testPopReturnsLastPushedElement() {
        MyStack<Integer> stack = new MyStack<>();
        stack.push(1);
        stack.push(2);
        assertEquals(2, stack.pop());
    }

    @Test
    void testPopDecreasesSize() {
        MyStack<Integer> stack = new MyStack<>();
        stack.push(10);
        stack.push(20);
        stack.pop();
        assertEquals(1, stack.size());
    }

    @Test
    void testPopAllMakesStackEmpty() {
        MyStack<Integer> stack = new MyStack<>();
        stack.push(1);
        stack.pop();
        assertTrue(stack.isEmpty());
    }

    @Test
    void testPeekFromEmptyStackThrows() {
        MyStack<Integer> stack = new MyStack<>();
        assertThrows(NoSuchElementException.class, stack::peek);
    }

    @Test
    void testPeekReturnsTopWithoutRemoving() {
        MyStack<Integer> stack = new MyStack<>();
        stack.push(1);
        stack.push(2);
        assertAll(
            () -> assertEquals(2, stack.peek()),
            () -> assertEquals(2, stack.size())
        );
    }

    @Test
    void testLIFOOrder() {
        MyStack<Integer> stack = new MyStack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        assertAll(
            () -> assertEquals(3, stack.pop()),
            () -> assertEquals(2, stack.pop()),
            () -> assertEquals(1, stack.pop())
        );
    }

    @Test
    void testPushAfterPop() {
        MyStack<Integer> stack = new MyStack<>(2);
        stack.push(1);
        stack.push(2);
        stack.pop();
        stack.push(3);
        assertAll(
            () -> assertEquals(3, stack.peek()),
            () -> assertEquals(2, stack.size())
        );
    }

}
