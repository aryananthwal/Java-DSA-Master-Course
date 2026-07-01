# Problem Solving Approaches

## Prefix Sum

Approach:

- Create a new prefix array.
- Store cumulative sums.
- Use subtraction to answer range queries.

---

## Range Sum Query

Approach:

- Build Prefix Sum once.
- For every query:
  - If left == 0:
    Answer = prefix[right]
  - Else:
    Answer = prefix[right] - prefix[left - 1]

---

## Left Rotation

Approach:

- Store the first element.
- Shift remaining elements left.
- Place the stored element at the end.

---

## Right Rotation

Approach:

- Store the last element.
- Shift elements right.
- Place the stored element at index 0.

---

## Rotate by K

Approach:

- Compute:
  k = k % n
- Rotate according to K positions.