# Day 01 — Valid Palindrome

**LeetCode:** [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/)

**Topic:** Two Pointers

## Problem Summary

Determine whether a given string is a palindrome, considering only alphanumeric characters and ignoring case.

## Approach: Two Pointers

1. Initialize `left` at the beginning and `right` at the end.
2. Skip characters that are not letters or digits.
3. Convert characters to lowercase while comparing.
4. If the characters differ, return `false`.
5. If they match, move both pointers inward.
6. If the pointers meet or cross, return `true`.

## Complexity Analysis

- **Time Complexity:** O(n)
- **Auxiliary Space Complexity:** O(1)

## Key Learnings

- Understood the Two Pointers technique.
- Practised skipping non-alphanumeric characters.
- Learned case-insensitive character comparisons.
- Improved understanding of time and space complexity.

## Problem 2: Two Sum II - Input Array Is Sorted

- **LeetCode:** [167. Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)
- **Difficulty:** Medium
- **Topic:** Two Pointers

### Approach
- Initialize `left` at the beginning and `right` at the end.
- Calculate the sum of both elements.
- If sum equals target, return their 1-indexed positions.
- If sum is smaller, move `left` forward.
- If sum is larger, move `right` backward.

### Complexity
- Time: O(n)
- Space: O(1)

### Learning
- Practiced the Two Pointers technique on a sorted array.
- Understood the difference between 0-based and 1-based indexing.

## Problem 3: Move Zeroes

- **LeetCode:** [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/)
- **Difficulty:** Easy
- **Topic:** Two Pointers

### Approach
- Use two pointers: `i` scans the array and `j` tracks the next position for a non-zero element.
- If `nums[i]` is non-zero, swap `nums[i]` and `nums[j]`.
- Increment both pointers after swapping.
- If `nums[i]` is zero, increment only `i`.

### Complexity
- Time: O(n)
- Space: O(1)

### Learning
- Practiced in-place array modification.
- Learned how to swap two array elements using a temporary variable.
- Understood the slow and fast pointer technique.