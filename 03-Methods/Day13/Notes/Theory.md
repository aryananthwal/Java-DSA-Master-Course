# Day 13 – Methods / Functions (Part 1)

## Objective

Understand how methods help organize code, improve readability, and promote code reusability.

---

# What is a Method?

A method is a block of code that performs a specific task and can be called whenever needed.

Instead of writing the same code multiple times, we write it once inside a method and call it whenever required.

---

# Advantages of Methods

- Code Reusability
- Better Readability
- Easier Debugging
- Easier Maintenance
- Modular Programming

---

# Syntax

```java
returnType methodName(parameters) {
    // code
}
```

Example:

```java
void greet() {
    System.out.println("Hello");
}
```

---

# Method Calling

A method executes only when it is called.

Example:

```java
greet();
```

---

# Parameters

Parameters receive values from the caller.

Example:

```java
void add(int a, int b)
```

---

# Arguments

Arguments are the actual values passed while calling a method.

Example:

```java
add(10, 20);
```

---

# Return Type

A method can return a value.

Example:

```java
int square(int n) {
    return n * n;
}
```

---

# Void Method

A void method does not return any value.

Example:

```java
void display() {
    System.out.println("Welcome");
}
```

---

# Call Stack (Basic Idea)

Whenever a method is called:

1. Memory is allocated.
2. The method executes.
3. Control returns to the caller.

---

# Key Learnings

✔ Methods reduce code duplication.

✔ Parameters receive data.

✔ Arguments send data.

✔ Return values provide results.

✔ Void methods perform actions without returning values.

---

# Revision Summary

- Method → Reusable block of code
- Parameter → Variable in method definition
- Argument → Actual value passed
- Return Type → Value returned by method
- void → No return value