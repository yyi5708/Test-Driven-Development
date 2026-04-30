package edu.rit.swen352.tdd.hard;

import java.lang.reflect.Array;
import java.util.Arrays;

/**
 * MyList is a flexible-sized sequence of elements with no gaps.
 *
 * <p>
 * You must implement these features:
 * <ul>
 * <li>constructor: with varargs of initial elements</li>
 * <li>isEmpty: queries if the list is empty</li>
 * <li>size: queries how many elements in the list</li>
 * <li>get: returns the element at a specific index;
 * throw {@link java.util.NoSuchElementException} if the index is outside the
 * size of the list</li>
 * <li>add: add an element to the end of the list; nulls not allowed</li>
 * <li>remove: remove an element by index</li>
 * <li>forEach: iterates over each element and executes the
 * {@link java.util.function.Consumer} parameter</li>
 * </ul>
 *
 * @param <T> the type of elements in the list.
 */
public class MyList<T> {

    private static final int DEFAULT_CAPACITY = 5;
    private Object[] elements;
    private int size;

    @SuppressWarnings("unchecked")
    public MyList(T... elements) {
        if (elements == null) {
            this.elements = new Object[DEFAULT_CAPACITY];
            this.size = 0;
        }

        for (T element : elements) {
            if (element == null) {
                throw new IllegalArgumentException("Null elements are not allowed");
            }
        }

        this.elements = Arrays.copyOf(elements, Math.max(elements.length, DEFAULT_CAPACITY));
        this.size = elements.length;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int size() {
        return this.size;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= this.size) {
            throw new java.util.NoSuchElementException("Index out of bounds");
        }
        return (T) this.elements[index];
    }

    public void add(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Null elements are not allowed");
        }
        if (this.size == this.elements.length) {
            this.elements = Arrays.copyOf(this.elements, this.elements.length * 2);
        }
        this.elements[this.size] = element;
        this.size++;
    }

    public void remove(int index) {
        if (index < 0 || index >= this.size) {
            throw new java.util.NoSuchElementException("Index out of bounds");
        }
        for (int i = index; i < this.size - 1; i++) {
            this.elements[i] = this.elements[i + 1];
        }
        this.elements[this.size - 1] = null;
        this.size--;
    }

    public void forEach(java.util.function.Consumer<? super T> action) {
        for (int i = 0; i < this.size; i++) {
            @SuppressWarnings("unchecked")
            T element = (T) this.elements[i];
            action.accept(element);
        }
    }

}
