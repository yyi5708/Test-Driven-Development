package edu.rit.swen352.tdd.hard;

import java.util.NoSuchElementException;

public class MyStack<T> {

    private final int capacity;
    private static final int DEFAULT_CAPACITY = 16;
    private int top = 0;
    private final Object[] elements;

    public MyStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }
        this.capacity = capacity;
        this.elements = new Object[capacity];
    }

    public MyStack() {
        this(DEFAULT_CAPACITY);
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isEmpty() {
        return top == 0;
    }

    public int size() {
        return top;
    }

    public void push(T element) {
        if (top == capacity) {
            throw new IllegalStateException("Stack is full");
        }
        elements[top++] = element;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        T value = (T) elements[--top];
        elements[top] = null;
        return value;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return (T) elements[top - 1];
    }
    
}
