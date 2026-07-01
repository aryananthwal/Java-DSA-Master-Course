# Day 12 – Arrays (Part 4)

## Objective

Learn Prefix Sum for efficient range queries, perform array rotations, and solve important interview-oriented array problems.

---

# Prefix Sum

Prefix Sum stores cumulative sums of an array.

Example:

Array:

10 20 30 40 50

Prefix Sum:

10 30 60 100 150

Formula:

prefix[i] = prefix[i-1] + arr[i]

---

# Why Prefix Sum?

Without Prefix Sum:

Every query requires traversing the array.

Time Complexity:

O(n)

With Prefix Sum:

Each query can be answered in constant time.

Time Complexity:

O(1)

after preprocessing.

---

# Range Sum Query

Find the sum of elements between two indexes.

Example:

Array:

10 20 30 40 50

Query:

Index 1 to Index 3

Answer:

20 + 30 + 40 = 90

Using Prefix Sum:

Range Sum = prefix[right] - prefix[left-1]

---

# Array Rotation

Rotation moves elements without changing their relative order.

Example:

Original:

1 2 3 4 5

Left Rotation by 1:

2 3 4 5 1

Right Rotation by 1:

5 1 2 3 4

---

# Rotation by K Positions

Rotate the array multiple times.

Example:

Original:

1 2 3 4 5

Rotate Right by 2

Result:

4 5 1 2 3

---

# Interview Problems

Problems solved today include:

- Prefix Sum
- Range Sum
- Left Rotation
- Right Rotation
- Rotate by K
- Basic Array Interview Questions

---

# Key Learnings

✔ Prefix Sum speeds up repeated range queries.

✔ Array rotation is a common interview topic.

✔ Preprocessing can significantly improve performance.

✔ Efficient thinking is more important than brute force.

---

# Revision Summary

- Prefix Sum → Preprocessing
- Range Query → O(1)
- Rotation → Rearranging elements
- Rotate by K → Modular indexing