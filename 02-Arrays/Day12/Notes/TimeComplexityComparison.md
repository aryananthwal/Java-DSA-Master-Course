# Time Complexity Comparison

## Range Sum Without Prefix Sum

For every query:

Traverse the required part of the array.

Time Complexity:

O(n)

---

## Range Sum With Prefix Sum

Build Prefix Sum once.

Preprocessing:

O(n)

Each Query:

O(1)

---

## Why This Matters

When there are many queries on the same array, Prefix Sum greatly reduces the total execution time by avoiding repeated calculations.