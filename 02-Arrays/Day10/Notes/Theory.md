# Day 10 – Arrays (Part 2)

## Objective

Learn common array operations such as searching, reversing, counting frequencies, and finding the largest and second largest elements.

---

# Linear Search

Linear Search checks every element one by one until the required element is found.

### Algorithm

1. Start from index 0.
2. Compare current element with the target.
3. If found, return the index.
4. Otherwise continue.
5. If the loop ends, the element is not present.

### Time Complexity

O(n)

### Space Complexity

O(1)

---

# Frequency Count

Frequency Count determines how many times each element appears in an array.

Example:

Array:

1 2 2 3 1 2

Output:

1 → 2 times

2 → 3 times

3 → 1 time

Applications:

- Data Analysis
- Duplicate Detection
- Histogram Generation

---

# Reverse Array

Reversing means arranging the array elements in the opposite order.

Original:

10 20 30 40 50

Reversed:

50 40 30 20 10

Common approach:

Use two pointers:

- Left starts from 0
- Right starts from n-1

Swap until they meet.

---

# Largest Element

Traverse the array while maintaining the maximum value found so far.

Algorithm:

- Assume first element is largest.
- Compare with remaining elements.
- Update maximum whenever a larger value is found.

Time Complexity:

O(n)

---

# Second Largest Element

Maintain two variables:

largest

secondLargest

Update both while traversing the array.

Important:

The second largest must be different from the largest.

---

# Key Learnings

✔ Linear Search scans one element at a time.

✔ Reversing arrays introduces two-pointer logic.

✔ Largest and Second Largest are classic interview questions.

✔ Frequency Count introduces counting logic.

---

# Revision Summary

- Linear Search → O(n)
- Reverse Array → Two Pointers
- Largest → Single Traversal
- Second Largest → Two Variables
- Frequency → Counting Occurrences