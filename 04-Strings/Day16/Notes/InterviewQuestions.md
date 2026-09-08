# Day 16 – Interview Questions & Answers

## Q1. What does `substring()` do?

The `substring()` method extracts a portion of a String.

The starting index is included and the ending index is excluded.

Example:

```java
String str = "Programming";

System.out.println(str.substring(0, 4));
```

Output:

```text
Prog
```

---

## Q2. What is the difference between `substring(start)` and `substring(start, end)`?

`substring(start)` returns the String from the given starting index until the end.

`substring(start, end)` returns the String from the starting index up to, but not including, the ending index.

---

## Q3. What does `trim()` do?

The `trim()` method removes leading and trailing spaces from a String.

It does not remove spaces between words.

---

## Q4. What does `replace()` do?

The `replace()` method is used to replace characters or character sequences in a String.

Example:

```java
String str = "Java";

System.out.println(str.replace('a', 'o'));
```

Output:

```text
Jovo
```

---

## Q5. What does `split()` do?

The `split()` method divides a String into multiple parts based on a specified delimiter.

It returns a String array.

Example:

```java
String str = "Java Python C++";

String[] result = str.split(" ");
```

---

## Q6. What is StringBuilder?

`StringBuilder` is a Java class used to create and modify sequences of characters.

It provides methods such as:

- `append()`
- `insert()`
- `delete()`
- `reverse()`

---

## Q7. Is StringBuilder mutable?

Yes.

StringBuilder is mutable, which means its contents can be changed after the object is created.

---

## Q8. Why do we use StringBuilder?

StringBuilder is useful when we need to perform multiple modifications to a sequence of characters.

It is commonly used for operations such as appending, inserting, deleting and reversing characters.

---

## Q9. How can we reverse a String using StringBuilder?

We can create a StringBuilder using the String and then call the `reverse()` method.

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

## Q10. What is a palindrome String?

A palindrome String is a String that remains the same when read forward and backward.

Examples:

- `madam`
- `level`
- `racecar`

---

## Q11. How can we check whether a String is a palindrome?

We can reverse the String and compare it with the original String.

If both Strings are equal, the String is a palindrome.

Example:

```java
String str = "madam";

String reverse = new StringBuilder(str).reverse().toString();

if (str.equals(reverse)) {
    System.out.println("Palindrome");
} else {
    System.out.println("Not a Palindrome");
}
```

---

## Q12. What is the difference between String and StringBuilder?

String is immutable, while StringBuilder is mutable.

StringBuilder is useful when repeated modifications are required.

---

## Q13. Is String mutable?

No.

String is immutable.

Once a String object is created, its contents cannot be changed.

---

## Q14. What happens if invalid indexes are passed to `substring()`?

Java throws a `StringIndexOutOfBoundsException`.

---

## Q15. Does `trim()` remove spaces between words?

No.

It only removes leading and trailing spaces.

For example:

```text
"  Hello World  "
```

becomes:

```text
"Hello World"
```

---

## Q16. What does `split()` return?

The `split()` method returns an array of Strings.

Example:

```java
String str = "Java Python C++";

String[] result = str.split(" ");
```

Here, `result` is a `String[]`.

---

## Q17. Which method of StringBuilder is used to reverse a String?

The `reverse()` method is used to reverse the contents of a StringBuilder.

---

## Q18. Can StringBuilder be converted into String?

Yes.

The `toString()` method can be used to convert a StringBuilder into a String.

Example:

```java
StringBuilder sb = new StringBuilder("Hello");

String str = sb.toString();

System.out.println(str);
```

Output:

```text
Hello
```

---

## Q19. What is the main difference between String and StringBuilder?

The main difference is mutability.

- String is immutable.
- StringBuilder is mutable.

---

## Q20. Why is palindrome checking important?

Palindrome checking is a basic String problem that helps practice:

- String comparison
- String reversal
- String manipulation
- Problem-solving