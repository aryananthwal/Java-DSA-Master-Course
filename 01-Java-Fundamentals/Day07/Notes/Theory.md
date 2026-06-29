# Day 7 - Loops, Patterns & Repetition

## Objective

Learn how loops help execute repetitive tasks efficiently and understand when to use each type of loop.

---

# Why Loops?

Without loops:

```java
System.out.println("Hello");
System.out.println("Hello");
System.out.println("Hello");
```

With a loop:

```java
for(int i = 1; i <= 3; i++) {
    System.out.println("Hello");
}
```

Loops reduce code repetition and improve readability.

---

# for Loop

Used when the number of iterations is known.

### Syntax

```java
for(initialization; condition; update) {
    // code
}
```

Example:

```java
for(int i = 1; i <= 5; i++) {
    System.out.println(i);
}
```

---

# while Loop

Used when the number of iterations is unknown.

### Syntax

```java
while(condition) {
    // code
}
```

Example:

```java
int i = 1;

while(i <= 5) {
    System.out.println(i);
    i++;
}
```

---

# do-while Loop

Executes the loop body at least once.

### Syntax

```java
do {
    // code
} while(condition);
```

Example:

```java
int i = 1;

do {
    System.out.println(i);
    i++;
} while(i <= 5);
```

---

# Difference Between Loops

| Loop | Condition Checked |
|------|-------------------|
| for | Before execution |
| while | Before execution |
| do-while | After execution |

---

# Patterns

Patterns are commonly used to strengthen nested loop concepts.

Example:

*
**
***
****
*****

Patterns improve logical thinking and prepare you for DSA.

---

# Nested Loops

A loop inside another loop.

Example:

```java
for(int i = 1; i <= 5; i++) {
    for(int j = 1; j <= i; j++) {
        System.out.print("*");
    }
    System.out.println();
}
```

---

# Key Learnings

✔ Loops reduce repetition.

✔ for loop is best when iterations are known.

✔ while loop is suitable when the stopping condition depends on runtime.

✔ do-while executes at least once.

✔ Nested loops are useful for patterns.

---

# Revision Summary

- for → Known iterations
- while → Unknown iterations
- do-while → Executes at least once
- Nested loops → Patterns