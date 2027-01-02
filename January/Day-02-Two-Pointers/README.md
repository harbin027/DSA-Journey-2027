# Day 2 — Two Pointers

## Problems Solved

### 1. Container With Most Water

- **LeetCode:** [#11](https://leetcode.com/problems/container-with-most-water/)
- **Difficulty:** Medium
- **Topic:** Two Pointers

**Approach:**
- Initialized pointers at opposite ends.
- Calculated area using the shorter height and width.
- Moved the pointer at the shorter height.

**Complexity:**
- Time: O(n)
- Space: O(1)

### 2. 3Sum

- **LeetCode:** [#15](https://leetcode.com/problems/3sum/)
- **Difficulty:** Medium
- **Topic:** Sorting + Two Pointers

**Approach:**
- Sorted the array.
- Fixed one element and used two pointers to find the remaining two.
- Skipped duplicate values to ensure unique triplets.

**Complexity:**
- Time: O(n²)
- Auxiliary Space: O(1), excluding sorting implementation and output.

### 3. 3Sum Closest

- **LeetCode:** [#16](https://leetcode.com/problems/3sum-closest/)
- **Difficulty:** Medium
- **Topic:** Sorting + Two Pointers

**Approach:**
- Sorted the array.
- Fixed one element and used two pointers.
- Used `Math.abs()` to compare the difference between the current sum and target.
- Updated the closest sum whenever a better sum was found.
- Moved pointers according to whether the sum was smaller or greater than the target.

**Complexity:**
- Time: O(n²)
- Auxiliary Space: O(1), excluding sorting implementation.

### 4. 4Sum

- **LeetCode:** [#18](https://leetcode.com/problems/4sum/)
- **Difficulty:** Medium
- **Topic:** Sorting + Two Pointers

**Approach:**
- Sorted the array.
- Fixed the first two elements using nested loops.
- Used two pointers to find the remaining two elements.
- Skipped duplicates to ensure unique quadruplets.
- Used `long` to prevent integer overflow while calculating the sum.

**Complexity:**
- Time: O(n³)
- Auxiliary Space: O(1), excluding sorting implementation and output.

---

## Day 2 Summary

- Problems Solved: 4
- Topics: Two Pointers, Sorting
- Language: Java

**Consistency over perfection. One problem at a time!** 🚀