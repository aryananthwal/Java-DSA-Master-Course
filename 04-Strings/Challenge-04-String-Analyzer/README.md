# Challenge 04 – String Analyzer

## 📌 Objective

Build a Java program that analyzes a given String and provides useful information about its contents.

---

## 🎯 Problem Statement

Create a program that accepts a String from the user and analyzes it.

The program should calculate:

- Total String length
- Number of vowels
- Number of consonants
- Number of digits
- Number of spaces
- Number of special characters

---

## 📚 Concepts Used

- String
- String input using `Scanner`
- `length()`
- `charAt()`
- `Character` class
- `isLetter()`
- `isDigit()`
- `isWhitespace()`
- `toLowerCase()`
- `if-else`
- `for` loop
- Character comparison

---

## 💻 Example

### Input

```text
Hello Java 123!
```

### Output

```text
--- String Analysis ---

Length: 15
Vowels: 4
Consonants: 5
Digits: 3
Spaces: 2
Special Characters: 1
```

---

## 🧠 Approach

1. Take String input from the user.
2. Traverse the String character by character.
3. Check whether each character is a letter, digit, space, or special character.
4. If the character is a letter, check whether it is a vowel or consonant.
5. Maintain separate counters for each category.
6. Display the final analysis.

---

## 🔍 What This Challenge Practices

This challenge combines several String concepts learned during Module 4.

It provides practice with:

- Character traversal
- Character classification
- String length
- Conditional logic
- Frequency-style counting
- Problem-solving using Strings

---

## 🚀 Possible Improvements

The program can later be extended to include:

- Character frequency
- Word count
- Most frequent character
- Palindrome checking
- Anagram checking
- Uppercase and lowercase count

---

## ✅ Status

**Challenge 04 – Completed**