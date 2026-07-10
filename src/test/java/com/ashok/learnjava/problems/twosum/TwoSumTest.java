package com.ashok.learnjava.problems.twosum;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class TwoSumTest {

    private final TwoSum solution = new TwoSum();

    @Test
    void findsIndicesForClassicExample() {
        assertArrayEquals(new int[] {0, 1}, solution.solve(new int[] {2, 7, 11, 15}, 9));
    }

    @Test
    void findsIndicesWhenAnswerIsNotFirstPair() {
        assertArrayEquals(new int[] {1, 2}, solution.solve(new int[] {3, 2, 4}, 6));
    }

    @Test
    void handlesDuplicateValues() {
        assertArrayEquals(new int[] {0, 1}, solution.solve(new int[] {3, 3}, 6));
    }
}
