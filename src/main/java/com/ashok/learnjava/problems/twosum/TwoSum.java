package com.ashok.learnjava.problems.twosum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1 — Two Sum
 * https://leetcode.com/problems/two-sum/
 */
public class TwoSum {

    public int[] solve(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[] {seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        throw new IllegalArgumentException("No two sum solution");
    }

    public static void main(String[] args) {
        TwoSum solution = new TwoSum();
        System.out.println(Arrays.toString(solution.solve(new int[] {2, 7, 11, 15}, 9)));
        System.out.println(Arrays.toString(solution.solve(new int[] {3, 2, 4}, 6)));
        System.out.println(Arrays.toString(solution.solve(new int[] {3, 3}, 6)));
    }
}
