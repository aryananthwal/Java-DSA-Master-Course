# Day 8 - Advanced Loops, break, continue, Prime Numbers, Factorial & Number Problems

## Objective

Use loops to solve mathematical and logical problems while understanding how break and continue control loop execution.

---

# break Statement

The `break` statement immediately terminates the loop.

Example:

```java
for(int i = 1; i <= 10; i++) {
    if(i == 5)
        break;

    System.out.println(i);
}
```

Output:

1
2
3
4

---

# continue Statement

The `continue` statement skips the current iteration and moves to the next one.

Example:

```java
for(int i = 1; i <= 5; i++) {
    if(i == 3)
        continue;

    System.out.println(i);
}
```

Output:

1
2
4
5

---

# Prime Number

A prime number has exactly two factors:

- 1
- Itself

Examples:

2

3

5

7

11

---

# Factorial

Factorial of n:

n!

Example:

5!

5 × 4 × 3 × 2 × 1

=120

---

# Common Number Problems

- Count Digits
- Reverse Number
- Sum of Digits
- Palindrome Number
- Armstrong Number (later if not covered)
- Prime Number
- Factorial

These problems strengthen loop logic and prepare you for DSA.

---

# Best Practices

✔ Trace loops using paper if logic becomes confusing.

✔ Test edge cases like 0, 1, and negative numbers (where applicable).

✔ Avoid unnecessary nested loops.

---

# Key Learnings

- break exits the loop.
- continue skips one iteration.
- Loops solve many mathematical problems.
- Number problems improve logical thinking.

---

# Revision Summary

- break → Exit loop
- continue → Skip iteration
- Prime → Two factors
- Factorial → Product from 1 to n
- Number problems → Loop practice