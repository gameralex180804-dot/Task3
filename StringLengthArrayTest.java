package ru.bauman.task3;

import java.util.Arrays;
import java.util.NoSuchElementException;

public final class StringLengthArrayTest {
    private static final double EPSILON = 1e-9;

    private StringLengthArrayTest() {
    }

    public static void main(String[] args) {
        testAscendingOrder();
        testMaximum();
        testAverageLength();
        testEqualLengthOrder();
        testEmptyArray();
        testNullIsRejected();
        System.out.println("All StringLengthArray tests passed.");
    }

    private static void testAscendingOrder() {
        StringLengthArray strings = createFilledArray();
        String[] expected = {"я", "кот", "стол", "программа"};
        assertArrayEquals(expected, strings.toArray());
    }

    private static void testMaximum() {
        StringLengthArray strings = createFilledArray();
        assertEquals("программа", strings.getMaximum());
    }

    private static void testAverageLength() {
        StringLengthArray strings = createFilledArray();
        double expected = (1.0 + 3 + 4 + 9) / 4;
        if (Math.abs(expected - strings.getAverageLength()) > EPSILON) {
            throw new AssertionError("Unexpected average length.");
        }
    }

    private static void testEqualLengthOrder() {
        StringLengthArray strings = new StringLengthArray();
        strings.add("кот");
        strings.add("дом");
        assertArrayEquals(new String[]{"кот", "дом"}, strings.toArray());
    }

    private static void testEmptyArray() {
        StringLengthArray strings = new StringLengthArray();
        assertThrows(NoSuchElementException.class, strings::getMaximum);
        assertThrows(NoSuchElementException.class, strings::getAverageLength);
    }

    private static void testNullIsRejected() {
        StringLengthArray strings = new StringLengthArray();
        assertThrows(IllegalArgumentException.class, () -> strings.add(null));
    }

    private static StringLengthArray createFilledArray() {
        StringLengthArray strings = new StringLengthArray();
        strings.add("стол");
        strings.add("я");
        strings.add("программа");
        strings.add("кот");
        return strings;
    }

    private static void assertArrayEquals(String[] expected, String[] actual) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(
                    "Expected " + Arrays.toString(expected)
                            + ", but got " + Arrays.toString(actual)
            );
        }
    }

    private static void assertEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected " + expected + ", but got " + actual);
        }
    }

    private static void assertThrows(
            Class<? extends Throwable> expectedType,
            Runnable action
    ) {
        try {
            action.run();
            throw new AssertionError(expectedType.getSimpleName() + " was expected.");
        } catch (Throwable throwable) {
            if (!expectedType.isInstance(throwable)) {
                throw new AssertionError("Unexpected exception type.", throwable);
            }
        }
    }
}