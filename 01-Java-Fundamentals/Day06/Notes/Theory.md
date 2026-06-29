# Day 6 - Switch Statement, Menu Driven Programs & Mini Calculator

## Objective

Learn how the switch statement simplifies multiple conditional checks and use it to build menu-driven applications.

---

# Switch Statement

The switch statement is used when one variable is compared against multiple possible values.

### Syntax

```java
switch (expression) {

    case value1:
        // code
        break;

    case value2:
        // code
        break;

    default:
        // code
}
```

---

# Components

- switch
- case
- break
- default

---

# break Statement

The break statement terminates the current case.

Without break, execution continues into the next case (fall-through).

---

# default Case

Executed when none of the cases match.

---

# Advantages of Switch

- Cleaner than long else-if ladders.
- Easier to read.
- Better for menu-driven applications.

---

# Menu Driven Programs

A menu-driven program allows the user to choose an option from a list.

Example:

1. Addition

2. Subtraction

3. Multiplication

4. Division

5. Exit

---

# Mini Calculator

The Mini Calculator combines:

- Scanner
- Switch
- Arithmetic Operators

to perform calculations based on the user's choice.

---

# Key Learnings

✔ switch simplifies multiple choices.

✔ break prevents fall-through.

✔ default handles invalid choices.

✔ Menu-driven programs improve user interaction.

---

# Revision Summary

- switch → Multiple choices
- case → Option
- break → Exit case
- default → Invalid choice