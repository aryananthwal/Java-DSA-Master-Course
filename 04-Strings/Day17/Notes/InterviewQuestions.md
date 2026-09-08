# Day 17 – Interview Questions & Answers

## Q1. What is character frequency?

Character frequency is the number of times a particular character occurs in a String.

For example, in `banana`:

```text
b → 1
a → 3
n → 2
```

---

## Q2. How can we count character frequency using an array?

We can create a frequency array and use the character value as an index.

Example:

```java
String str = "banana";

int[] frequency = new int[256];

for (int i = 0; i < str.length(); i++) {
    frequency[str.charAt(i)]++;
}
```

---

## Q3. What is an anagram?

Two Strings are anagrams if they contain the same characters with the same frequencies, but their order can be different.

Example:

```text
listen
silent
```

These two Strings are anagrams.

---

## Q4. How can we check whether two Strings are anagrams?

One approach is:

1. Check whether both Strings have the same length.
2. Count the characters of the first String.
3. Decrease the counts using the characters of the second String.
4. Check whether all frequencies become zero.

If all frequencies are zero, the Strings are anagrams.

---

## Q5. What is toggle case?

Toggle case means changing uppercase characters to lowercase and lowercase characters to uppercase.

Example:

```text
Hello World
```

becomes:

```text
hELLO wORLD
```

---

## Q6. Which Java methods can be used for checking character case?

Java provides methods such as:

- `Character.isUpperCase()`
- `Character.isLowerCase()`
- `Character.toUpperCase()`
- `Character.toLowerCase()`

---

## Q7. What is word count?

Word count means finding the total number of words present in a String.

For example:

```text
Java is easy to learn
```

contains 5 words.

---

## Q8. How can we count words in a String?

A simple approach is to split the String using spaces.

Example:

```java
String str = "Java is easy to learn";

String[] words = str.split(" ");

System.out.println(words.length);
```

Output:

```text
5
```

---

## Q9. What is hashing?

Hashing is a technique used to store and retrieve information efficiently using keys.

A hash function converts a key into a hash value that helps determine where the information can be stored.

---

## Q10. What is a HashMap?

`HashMap` is a Java collection that stores data in key-value pairs.

Example:

```java
HashMap<String, Integer> map = new HashMap<>();

map.put("Aryan", 10);
map.put("Java", 20);
```

Here:

```text
Key       Value
Aryan     10
Java      20
```

---

## Q11. Why is HashMap useful for character frequency?

A character can be used as the key and its frequency can be stored as the value.

For example:

```text
a → 3
b → 1
n → 2
```

This makes it convenient to count characters.

---

## Q12. What is the difference between an array and HashMap for frequency counting?

An array can be used when the possible characters have a known and limited range.

A HashMap is more flexible because it can store arbitrary keys and their corresponding frequencies.

---

## Q13. What is the purpose of `getOrDefault()` in HashMap?

`getOrDefault()` returns the value associated with a key.

If the key does not exist, it returns the specified default value.

Example:

```java
HashMap<Character, Integer> map = new HashMap<>();

int count = map.getOrDefault('a', 0);
```

If `'a'` is not present, `count` will be `0`.

---

## Q14. Can HashMap contain duplicate keys?

No.

A HashMap cannot contain duplicate keys.

If the same key is inserted again, its previous value is replaced.

---

## Q15. Can HashMap contain duplicate values?

Yes.

Different keys can have the same value.

Example:

```text
a → 2
b → 2
c → 2
```

---

## Q16. Why is hashing useful in DSA?

Hashing is useful because it can provide efficient lookup, insertion, and deletion in many common situations.

It is widely used for:

- Frequency counting
- Duplicate detection
- Searching
- Anagram problems
- Counting occurrences

---

## Q17. Can anagrams have different character orders?

Yes.

The order of characters can be different as long as both Strings contain the same characters with the same frequencies.

Example:

```text
listen
silent
```

---

## Q18. What is the main idea behind frequency counting?

The main idea is to maintain a count for every character or element and increase that count whenever the character or element appears.

---

## Q19. What is the difference between HashMap and HashSet?

`HashMap` stores key-value pairs.

`HashSet` stores unique elements.

Example:

```text
HashMap:
Character → Frequency

HashSet:
Unique Characters
```

---

## Q20. Why is hashing important for String problems?

Hashing provides an efficient way to store information about characters or words.

It is especially useful for frequency counting, anagrams, duplicate detection, and other problems where quick lookup is required.