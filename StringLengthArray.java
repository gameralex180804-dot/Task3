package ru.bauman.task3;

import java.util.Arrays;
import java.util.NoSuchElementException;

public final class StringLengthArray {
    private static final int DEFAULT_CAPACITY = 8;

    private String[] elements;
    private int size;

    public StringLengthArray() {
        elements = new String[DEFAULT_CAPACITY];
    }

    public void add(String value) {
        if (value == null) {
            throw new IllegalArgumentException("String must not be null.");
        }

        ensureCapacity();

        int insertionIndex = 0;
        while (insertionIndex < size
                && elements[insertionIndex].length() <= value.length()) {
            insertionIndex++;
        }

        System.arraycopy(
                elements,
                insertionIndex,
                elements,
                insertionIndex + 1,
                size - insertionIndex
        );
        elements[insertionIndex] = value;
        size++;
    }

    public String getMaximum() {
        checkNotEmpty();
        return elements[size - 1];
    }

    public double getAverageLength() {
        checkNotEmpty();

        int totalLength = 0;
        for (int i = 0; i < size; i++) {
            totalLength += elements[i].length();
        }
        return (double) totalLength / size;
    }

    public int size() {
        return size;
    }

    public String[] toArray() {
        return Arrays.copyOf(elements, size);
    }

    private void ensureCapacity() {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
    }

    private void checkNotEmpty() {
        if (size == 0) {
            throw new NoSuchElementException("The array is empty.");
        }
    }
}