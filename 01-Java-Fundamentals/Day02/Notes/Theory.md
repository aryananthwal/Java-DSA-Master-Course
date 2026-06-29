# Day 2 - Variables, Data Types, Memory & Type Casting

---

# Objective

Understand how Java stores information in memory using variables and data types.

Learn how values are converted from one data type to another.

---

# Variables

A variable is a named memory location that stores data.

Example

```java
int age = 20;
```

Here,

age → Variable Name

20 → Value

int → Data Type

---

# Rules for Naming Variables

✔ Can contain letters

✔ Can contain digits

✔ Can contain underscore (_)

✔ Can contain $

✔ Cannot start with a digit

✔ Cannot use keywords

✔ Java is Case Sensitive

Example

```java
int age;
int Age;
```

Both are different variables.

---

# Primitive Data Types

Java provides eight primitive data types.

| Data Type | Size | Example |
|------------|------|----------|
| byte | 1 byte | 100 |
| short | 2 bytes | 20000 |
| int | 4 bytes | 100000 |
| long | 8 bytes | 100000000L |
| float | 4 bytes | 12.5f |
| double | 8 bytes | 15.78 |
| char | 2 bytes | 'A' |
| boolean | true/false | true |

---

# Memory Representation

Every variable occupies memory.

Example

```java
int age = 20;
```

Memory

age

20

---

# Type Casting

Type Casting means converting one data type into another.

---

# Implicit Type Casting

Small

↓

Large

Example

byte

↓

short

↓

int

↓

long

↓

float

↓

double

No data loss.

---

# Explicit Type Casting

Large

↓

Small

Example

```java
double x = 15.78;

int y = (int)x;
```

Output

15

Decimal part is removed.

---

# Key Learnings

✔ Variables store data.

✔ Every variable has a data type.

✔ Memory allocation depends on data type.

✔ Type casting converts data types.

✔ Explicit casting may lose information.

---

# Revision Summary

Variables

↓

Data Types

↓

Memory

↓

Type Casting