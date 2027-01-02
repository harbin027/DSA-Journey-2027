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

### 5. Remove Duplicates from Sorted Array

- **LeetCode:** [#26](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
- **Difficulty:** Easy
- **Topic:** Two Pointers

**Approach:**
- Used two pointers to track unique elements and scan the array.
- Compared the current element with the last unique element.
- Moved unique elements forward in the array.
- Returned the count of unique elements.

**Complexity:**
- Time: O(n)
- Auxiliary Space: O(1)

### 6. Remove Duplicates from Sorted Array II

- **LeetCode:** [#80](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/)
- **Difficulty:** Medium
- **Topic:** Two Pointers

**Approach:**
- Used two pointers to track the position of valid elements and scan the array.
- Used a counter to allow at most two occurrences of each element.
- Skipped extra duplicates.
- Moved valid elements forward in the array in-place.
- Returned the new length of the modified array.

**Complexity:**
- Time: O(n)
- Auxiliary Space: O(1)

### 7. Merge Sorted Array

- **LeetCode:** [#88](https://leetcode.com/problems/merge-sorted-array/)
- **Difficulty:** Easy
- **Topic:** Two Pointers

**Approach:**
- Used pointers at the end of both sorted arrays.
- Compared elements from right to left.
- Placed the larger element at the end of `nums1`.
- Copied remaining elements from `nums2` when necessary.
- Merged the arrays in-place without using extra space.

**Complexity:**
- Time: O(m + n)
- Auxiliary Space: O(1)

### 8. Squares of a Sorted Array

- **LeetCode:** [#977](https://leetcode.com/problems/squares-of-a-sorted-array/)
- **Difficulty:** Easy
- **Topic:** Two Pointers

**Approach:**
- Initialized two pointers at opposite ends of the sorted array.
- Compared the absolute values at both pointers.
- Squared the larger absolute value.
- Filled the result array from right to left.
- Moved the pointer corresponding to the selected element.

**Complexity:**
- Time: O(n)
- Auxiliary Space: O(n)

---

## Day 2 Summary

- Problems Solved: 8
- Topics: Two Pointers, Sorting
- Language: Java

**Consistency over perfection. One problem at a time!** 🚀