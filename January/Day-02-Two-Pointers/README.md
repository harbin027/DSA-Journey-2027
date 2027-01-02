# Day 2 — Two Pointers

## Problem 1: Container With Most Water

- **LeetCode:** [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/)
- **Difficulty:** Medium
- **Topic:** Two Pointers

### Approach
- Initialize `left` at the beginning and `right` at the end.
- Calculate the area using the shorter line and the distance between pointers.
- Update the maximum area.
- Move the pointer pointing to the shorter line.
- Repeat until the pointers meet.

### Formula

`Area = Math.min(height[left], height[right]) * (right - left)`

### Complexity
- Time: O(n)
- Space: O(1)

### Learning
- Understood why the shorter pointer is moved.
- Practiced calculating maximum area using Two Pointers.
- Learned how to optimize a brute-force approach from O(n²) to O(n).