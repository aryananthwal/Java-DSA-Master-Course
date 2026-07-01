# Day 11 – Arrays (Part 3)

## Objective

Learn efficient searching using Binary Search and understand how insertion, deletion, and shifting work in arrays.

---

# Sorted Array

A sorted array stores elements in increasing or decreasing order.

Example:

10 20 30 40 50

Binary Search works only on sorted arrays.

---

# Binary Search

Binary Search repeatedly divides the search space into two halves until the target is found.

Instead of checking every element, it compares the target with the middle element.

### Algorithm

1. Set `low = 0`
2. Set `high = n - 1`
3. Find `mid = low + (high - low) / 2`
4. If `arr[mid] == target`, return the index.
5. If target is smaller, search the left half.
6. If target is larger, search the right half.
7. Repeat until `low > high`.

---

# Time Complexity

Best Case:

O(1)

Worst Case:

O(log n)

---

# Why Binary Search is Faster

Every comparison removes half of the remaining elements.

Example:

1000 elements

↓

500

↓

250

↓

125

↓

...

This makes Binary Search much faster than Linear Search on sorted arrays.

---

# Array Insertion

Arrays have fixed size.

To insert a new element:

1. Find the insertion position.
2. Shift all elements one position to the right.
3. Insert the new value.

Example:

Before:

10 20 40 50

Insert 30

After:

10 20 30 40 50

---

# Array Deletion

Deletion requires shifting elements to fill the empty space.

Example:

Before:

10 20 30 40 50

Delete 30

After:

10 20 40 50

---

# Array Shifting

Left Shift

10 20 30 40

↓

20 30 40 _

Right Shift

10 20 30 40

↓

_ 10 20 30 40

---

# Key Learnings

✔ Binary Search works only on sorted arrays.

✔ Binary Search is faster than Linear Search.

✔ Insertion and deletion require shifting elements.

✔ Arrays have fixed size, making insertion and deletion costly.

---

# Revision Summary

- Sorted Array → Required for Binary Search
- Binary Search → O(log n)
- Insertion → Right Shift
- Deletion → Left Shift
- Shifting → Array manipulation