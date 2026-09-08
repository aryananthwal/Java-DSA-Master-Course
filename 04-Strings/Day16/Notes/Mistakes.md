# Day 16 – Mistakes & Things to Remember

## substring()

- String indexes start from `0`.
- Starting index is included.
- Ending index is excluded.
- Always check whether the indexes are valid.
- Invalid indexes can cause `StringIndexOutOfBoundsException`.

---

## trim()

- `trim()` removes leading and trailing spaces.
- It does not remove spaces between words.
- String is immutable, so the returned String should be stored if needed.

---

## replace()

- `replace()` returns a new String.
- The original String is not modified.
- Make sure the correct character or sequence is being replaced.

---

## split()

- `split()` returns a String array.
- Use the correct delimiter.
- The resulting values can be accessed using array indexes.

---

## StringBuilder

- StringBuilder is mutable.
- StringBuilder and String are different.
- `reverse()` changes the contents of the StringBuilder.
- Use `toString()` when a String object is required.

---

## Reverse String

- Make sure the complete String is passed to StringBuilder.
- Remember that `reverse()` reverses the StringBuilder contents.

---

## Palindrome

- Store the original String before reversing it.
- Compare String contents using `equals()`.
- Do not use `==` for comparing String contents.

---

## General

- Always check String indexes carefully.
- Don't confuse String with StringBuilder.
- Practice combining multiple String methods to solve problems.