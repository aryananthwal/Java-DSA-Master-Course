# Day 16 – Strings (Part 2)

## Topics Covered

- `substring()`
- `trim()`
- `replace()`
- `split()`
- `StringBuilder`
- Reverse String
- Palindrome

---

## What I Learned

### substring()

The `substring()` method is used to extract a specific portion of a String using indexes.

The starting index is included, while the ending index is excluded.

Example:

```java
String str = "Programming";

String result = str.substring(0, 4);

System.out.println(result);
```

Output:

```text
Prog
```

---

### trim()

The `trim()` method is used to remove leading and trailing spaces from a String.

Example:

```java
String str = "   Hello World   ";

System.out.println(str.trim());
```

Output:

```text
Hello World
```

`trim()` does not remove spaces between words.

---

### replace()

The `replace()` method is used to replace characters or parts of a String.

Example:

```java
String str = "Java";

String result = str.replace('a', 'o');

System.out.println(result);
```

Output:

```text
Jovo
```

---

### split()

The `split()` method is used to divide a String into multiple parts based on a delimiter.

Example:

```java
String str = "Java Python C++";

String[] words = str.split(" ");

for (String word : words) {
    System.out.println(word);
}
```

Output:

```text
Java
Python
C++
```

The `split()` method returns a String array.

---

### StringBuilder

`StringBuilder` is a Java class used to create and modify sequences of characters.

Unlike String, StringBuilder is mutable.

Some commonly used methods are:

- `append()`
- `insert()`
- `delete()`
- `reverse()`

Example:

```java
StringBuilder sb = new StringBuilder("Hello");

sb.append(" World");

System.out.println(sb);
```

Output:

```text
Hello World
```

---

### Reverse String

A String can be reversed using the `reverse()` method of StringBuilder.

Example:

```java
String str = "Hello";

StringBuilder sb = new StringBuilder(str);

sb.reverse();

System.out.println(sb);
```

Output:

```text
olleH
```

---

### Palindrome

A palindrome is a String that remains the same when read forward and backward.

Examples:

- `madam`
- `level`
- `racecar`

A simple approach to check a palindrome is:

1. Store the original String.
2. Reverse the String.
3. Compare the original String with the reversed String.
4. If both are equal, the String is a palindrome.

Example:

```java
String str = "madam";

StringBuilder sb = new StringBuilder(str);

String reverse = sb.reverse().toString();

if (str.equals(reverse)) {
    System.out.println("Palindrome");
} else {
    System.out.println("Not a Palindrome");
}
```

Output:

```text
Palindrome
```

---

## Key Takeaways

- `substring()` is used to extract a portion of a String.
- `trim()` removes leading and trailing spaces.
- `replace()` is used to replace characters or parts of a String.
- `split()` divides a String into multiple parts.
- `split()` returns a String array.
- StringBuilder is mutable.
- `reverse()` can be used to reverse a String.
- A palindrome remains the same after reversal.
- String contents should be compared using `equals()`.