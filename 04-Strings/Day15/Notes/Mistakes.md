# Day 15 – Mistakes & Things to Remember

## String Input

- Remember the difference between `next()` and `nextLine()`.
- Be careful when using `nextLine()` after `nextInt()`.

## String Comparison

- Don't use `==` when the intention is to compare String contents.
- Use `.equals()` for content comparison.

## String Methods

- Remember that String indexes start from `0`.
- Check index boundaries when using `charAt()`.
- Make sure substring indexes are valid.

## String Pool

- Don't assume every String object is stored in exactly the same way.
- Understand the difference between String literals and objects created using `new`.

## General

- Strings are immutable.
- String methods generally return a new String rather than modifying the original String.