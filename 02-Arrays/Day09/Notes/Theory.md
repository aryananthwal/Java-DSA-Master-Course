# Day 9 - Arrays (Introduction, Declaration, Initialization, Input & Output)

## Objective

Learn the basics of arrays, how they store multiple values of the same data type, and how to access and print array elements.

---

# What is an Array?

An array is a collection of elements of the same data type stored in contiguous memory locations.

Instead of creating multiple variables:

```java
int a = 10;
int b = 20;
int c = 30;
```

We can write:

```java
int[] arr = {10, 20, 30};
```

---

# Why Do We Need Arrays?

Arrays help us:

- Store multiple values using one variable.
- Access elements using an index.
- Process large amounts of data efficiently.

---

# Characteristics of Arrays

- Fixed size
- Same data type
- Indexed from 0
- Stored in contiguous memory
- Random access using index

---

# Declaration

```java
int[] arr;
```

---

# Initialization

```java
arr = new int[5];
```

OR

```java
int[] arr = new int[5];
```

---

# Direct Initialization

```java
int[] arr = {10,20,30,40,50};
```

---

# Indexing

```
Index

0   1   2   3   4

10 20 30 40 50
```

Example:

```java
System.out.println(arr[0]);
```

Output:

```
10
```

---

# Input

Using Scanner:

```java
Scanner sc = new Scanner(System.in);

for(int i = 0; i < arr.length; i++) {
    arr[i] = sc.nextInt();
}
```

---

# Output

```java
for(int i = 0; i < arr.length; i++) {
    System.out.print(arr[i] + " ");
}
```

---

# Memory Representation

```
Index

0   1   2   3

Value

12 18 25 40
```

Each element occupies contiguous memory.

---

# Key Learnings

✔ Arrays store similar data.

✔ Arrays have fixed size.

✔ Index starts from 0.

✔ Arrays simplify data handling.

---

# Revision Summary

- Array → Collection
- Same Data Type
- Fixed Size
- Index starts from 0
- Stored Contiguously