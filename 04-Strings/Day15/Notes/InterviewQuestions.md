# Day 15 – Strings (Part 1) Interview Questions

## Q1. What is a String in Java?

A String is a sequence of characters used to represent text in Java.

Example:

String name = "Aryan";

---

## Q2. Is String a primitive data type?

No.

String is not a primitive data type. It is a class in Java.

Example:

String name = "Aryan";

Here, `String` is a class.

---

## Q3. Why is String considered an object in Java?

Because String is a class provided by Java.

When we create a String, we are creating an object of the String class.

Example:

String name = "Aryan";

---

## Q4. What is the String Pool?

The String Pool is a special area associated with the Java heap where String literals are stored.

Java reuses identical String literals from the pool instead of unnecessarily creating separate objects.

Example:

String a = "Hello";
String b = "Hello";

Both can refer to the same pooled String.

---

## Q5. Where are String literals stored?

String literals are stored in the String Pool.

Example:

String s = "Hello";

The literal `"Hello"` is placed in the String Pool.

---

## Q6. What is the difference between String literal and new String()?

Example:

String s1 = "Hello";
String s2 = new String("Hello");

The first creates or reuses the String literal from the String Pool.

The second explicitly creates a new String object.

---

## Q7. Why are Strings special in Java?

Strings are special because Java provides special support for String literals and maintains a String Pool.

Strings are also immutable.

---

## Q8. What is the difference between == and equals() for Strings?

`==` compares references, while `equals()` compares the actual contents of Strings.

Example:

String a = "Hello";
String b = "Hello";

a == b

may be true because both can refer to the same pooled object.

For comparing String contents, use:

a.equals(b)

---

## Q9. What does length() do?

The `length()` method returns the number of characters in a String.

Example:

String name = "Aryan";

System.out.println(name.length());

Output:

5

---

## Q10. What does charAt() do?

The `charAt()` method returns the character present at a particular index.

Example:

String name = "Aryan";

System.out.println(name.charAt(0));

Output:

A

String indexes start from 0.

---

## Q11. What is the difference between next() and nextLine()?

`next()` reads one word until whitespace.

`nextLine()` reads the complete line.

Example:

Input:

Aryan Anthwal

`next()` → Aryan

`nextLine()` → Aryan Anthwal

---

## Q12. What does substring() do?

The `substring()` method extracts a portion of a String.

Example:

String name = "Programming";

System.out.println(name.substring(0, 4));

Output:

Prog

The starting index is included, while the ending index is excluded.

---

## Q13. Are Strings mutable or immutable in Java?

Strings are immutable.

This means that once a String object is created, its contents cannot be changed.

Operations that appear to modify a String actually create another String.

---

## Q14. Why is String immutability important?

String immutability provides benefits such as:

- Security
- String Pool optimization
- Thread safety
- Predictable behavior

---

## Q15. What happens when we modify a String?

The original String is not changed.

A new String is created instead.

Example:

String s = "Hello";

s = s + " World";

The original `"Hello"` String remains unchanged, and `s` now refers to the new String `"Hello World"`.

---

# Quick Revision

| Concept | Answer |
|---|---|
| String | Sequence of characters / String object |
| Primitive? | No |
| String Pool | Stores/reuses String literals |
| `==` | Compares references |
| `equals()` | Compares contents |
| `length()` | Returns String length |
| `charAt()` | Returns character at an index |
| `next()` | Reads one token/word |
| `nextLine()` | Reads complete line |
| `substring()` | Extracts part of a String |
| String mutable? | No, immutable |

---

# Important Interview Points

1. String is a class, not a primitive data type.
2. String literals are stored in the String Pool.
3. `==` compares references.
4. `equals()` compares String contents.
5. Strings are immutable.
6. String indexes start from 0.
7. `next()` and `nextLine()` behave differently.
8. `substring()` uses a starting index and an ending index.