# Day 4 - Relational Operators, Logical Operators, Boolean Values & Decision Making

## Objective

Learn how Java compares values, evaluates conditions, and makes decisions using conditional statements.

---

# Relational Operators

Relational operators compare two values and return a boolean result (`true` or `false`).

| Operator | Meaning |
|----------|---------|
| == | Equal to |
| != | Not Equal to |
| > | Greater Than |
| < | Less Than |
| >= | Greater Than or Equal To |
| <= | Less Than or Equal To |

Example:

```java
int a = 10;
int b = 20;

System.out.println(a < b);   // true
System.out.println(a == b);  // false
```

---

# Boolean Values

The boolean data type stores only two values:

- true
- false

Example:

```java
boolean isJavaFun = true;
boolean isRainy = false;
```

---

# Logical Operators

Logical operators combine multiple conditions.

| Operator | Meaning |
|----------|---------|
| && | Logical AND |
| \|\| | Logical OR |
| ! | Logical NOT |

Example:

```java
int age = 20;
boolean hasID = true;

System.out.println(age >= 18 && hasID);
```

---

# Truth Table

### AND (&&)

| A | B | Result |
|---|---|--------|
| T | T | T |
| T | F | F |
| F | T | F |
| F | F | F |

---

### OR (||)

| A | B | Result |
|---|---|--------|
| T | T | T |
| T | F | T |
| F | T | T |
| F | F | F |

---

### NOT (!)

| A | !A |
|---|----|
| T | F |
| F | T |

---

# Decision Making

Java executes different blocks of code depending on whether a condition is true or false.

### if Statement

```java
if (age >= 18) {
    System.out.println("Eligible to Vote");
}
```

---

### if-else Statement

```java
if (age >= 18) {
    System.out.println("Adult");
} else {
    System.out.println("Minor");
}
```

---

### Nested if

Used when one condition depends on another.

Example:

```java
if (age >= 18) {
    if (hasID) {
        System.out.println("Entry Allowed");
    }
}
```

---

# Key Learnings

✔ Relational operators compare values.

✔ Logical operators combine multiple conditions.

✔ Boolean stores only true or false.

✔ Decision making controls the flow of a program.

---

# Revision Summary

- Relational Operators → Comparison
- Boolean → true / false
- Logical Operators → Combine conditions
- if → One decision
- if-else → Two choices
- Nested if → Multiple levels of decision