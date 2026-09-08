# Day 17 – Mistakes & Things to Remember

## Character Frequency

- Make sure the frequency array is large enough for the characters being handled.
- Use the character correctly as an index.
- Remember to increase the frequency whenever a character appears.

---

## Anagrams

- Both Strings must contain the same characters with the same frequencies.
- Different character order is allowed.
- Check the String lengths before comparing frequencies.
- Do not only check whether the same characters exist; their frequencies must also match.

---

## Toggle Case

- Check whether a character is uppercase or lowercase before changing it.
- Numbers and special characters should not be unnecessarily changed.
- Use the `Character` class methods when appropriate.

---

## Word Count

- Be careful with leading and trailing spaces.
- Multiple spaces can affect a simple `split(" ")` approach.
- Empty Strings should be handled carefully.
- Understand what is considered a word before counting.

---

## Hashing

- Hashing uses a key to efficiently store and retrieve information.
- Understand the difference between a key and a value.
- A HashMap cannot contain duplicate keys.
- A HashMap can contain duplicate values.

---

## HashMap

- Use `put()` to insert or update a key-value pair.
- Use `get()` to retrieve a value.
- `getOrDefault()` is useful when a key may not exist.
- Remember that HashMap stores key-value pairs.

---

## General

- Frequency counting is an important pattern in String problems.
- Anagrams are commonly solved using frequency counting.
- Hashing becomes very useful when the number or range of possible keys is not fixed.
- Always understand the problem before choosing between an array and a HashMap.