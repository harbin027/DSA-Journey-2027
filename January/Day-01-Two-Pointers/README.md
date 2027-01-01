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