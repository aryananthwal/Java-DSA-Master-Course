# Day 3 - User Input, Scanner Class, Arithmetic Operations & Expressions

## Objective

Learn how to take input from the user using the Scanner class and perform arithmetic calculations using operators and expressions.

---

# User Input

By default, Java programs execute using hardcoded values.

To make programs interactive, we take input from the user.

---

# Scanner Class

The Scanner class is used to read input from the keyboard.

Before using Scanner, import it:

```java
import java.util.Scanner;
```

Create Scanner Object:

```java
Scanner sc = new Scanner(System.in);
```

---

# Common Scanner Methods

| Method | Purpose |
|---------|---------|
| nextInt() | Reads an integer |
| nextDouble() | Reads a double |
| nextFloat() | Reads a float |
| next() | Reads one word |
| nextLine() | Reads a complete line |
| nextBoolean() | Reads true/false |

---

# Arithmetic Operators

| Operator | Meaning |
|----------|---------|
| + | Addition |
| - | Subtraction |
| * | Multiplication |
| / | Division |
| % | Modulus (Remainder) |

Example:

```java
int a = 10;
int b = 3;

System.out.println(a + b);
System.out.println(a - b);
System.out.println(a * b);
System.out.println(a / b);
System.out.println(a % b);
```

---

# Expressions

An expression is a combination of variables, constants, and operators that produces a value.

Example:

```java
int result = (a + b) * 2;
```

---

# Operator Precedence

Java follows BODMAS/PEMDAS rules.

Highest Priority:

()
↓

* / %

↓

+ -

---

# Key Learnings

✔ Scanner makes programs interactive.

✔ Different Scanner methods read different data types.

✔ Arithmetic operators perform calculations.

✔ Expressions combine values and operators to produce results.

---

# Revision Summary

- Scanner → User Input
- nextInt() → Integer Input
- nextDouble() → Decimal Input
- + - * / % → Arithmetic Operators
- Expressions produce values