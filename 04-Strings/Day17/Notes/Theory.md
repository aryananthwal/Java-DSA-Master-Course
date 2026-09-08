# Day 17 – Strings (Part 3)

## Topics Covered

- Character Frequency
- Anagrams
- Toggle Case
- Word Count
- Hashing Introduction

---

## What I Learned

### Character Frequency

Character frequency means counting how many times each character appears in a String.

For example, in the String:

```text
banana
```

The frequency of each character is:

```text
b → 1
a → 3
n → 2
```

Character frequency is useful in many String-based problems.

One simple approach is to use an array to store the frequency of characters.

Example:

```java
String str = "banana";

int[] frequency = new int[256];

for (int i = 0; i < str.length(); i++) {
    frequency[str.charAt(i)]++;
}
```

Here, the character is used as an index and its frequency is increased.

---

### Anagrams

Two Strings are called anagrams if they contain the same characters with the same frequencies, but their order may be different.

Example:

```text
listen
silent
```

Both Strings contain the same characters:

```text
l, i, s, t, e, n
```

Therefore, they are anagrams.

Another example:

```text
triangle
integral
```

Both contain the same characters with the same frequencies.

A common approach for checking anagrams is:

1. Check whether the lengths of both Strings are equal.
2. Count the frequency of characters in the first String.
3. Decrease the frequency for characters of the second String.
4. Check whether all frequencies become zero.
5. If they do, the Strings are anagrams.

---

### Toggle Case

Toggle case means changing:

- Lowercase characters to uppercase.
- Uppercase characters to lowercase.

Example:

```text
Hello World
```

After toggling the case:

```text
hELLO wORLD
```

A character can be checked using:

- `Character.isUpperCase()`
- `Character.isLowerCase()`
- `Character.toUpperCase()`
- `Character.toLowerCase()`

Example:

```java
char ch = 'A';

if (Character.isUpperCase(ch)) {
    ch = Character.toLowerCase(ch);
}

System.out.println(ch);
```

Output:

```text
a
```

---

### Word Count

Word count means finding the number of words present in a String.

Example:

```text
Java is easy to learn
```

There are:

```text
5 words
```

One simple approach is to split the String using spaces.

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

When working with real input, spaces should be handled carefully because there may be leading, trailing, or multiple spaces.

---

### Hashing Introduction

Hashing is a technique used to store and retrieve information efficiently using a key.

The basic idea is:

```text
Key → Hash Function → Hash Value → Storage Location
```

Hashing is especially useful when we need to quickly find, count, or store information.

For example, character frequencies can also be maintained using a hashing-based data structure.

Java provides classes such as:

- `HashMap`
- `HashSet`

---

### HashMap

`HashMap` stores data in key-value pairs.

Example:

```java
HashMap<Character, Integer> frequency = new HashMap<>();

String str = "banana";

for (char ch : str.toCharArray()) {
    frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
}
```

The resulting frequency information is conceptually:

```text
b → 1
a → 3
n → 2
```

---

### Why Hashing is Useful in String Problems

Hashing can make many String problems easier because it allows us to store information associated with a key.

For example:

```text
Character → Frequency
```

or:

```text
Word → Frequency
```

This is useful for problems involving:

- Character frequency
- Duplicate characters
- Anagrams
- Counting words
- Finding repeated elements

---

## Key Takeaways

- Character frequency tells us how many times each character occurs.
- Frequency arrays can be used to count characters efficiently.
- Anagrams contain the same characters with the same frequencies.
- Toggle case changes uppercase characters to lowercase and lowercase characters to uppercase.
- Word count determines the number of words present in a String.
- Hashing is useful for storing and retrieving information efficiently.
- `HashMap` stores data in key-value pairs.
- Hashing is commonly used in frequency-counting and String problems.