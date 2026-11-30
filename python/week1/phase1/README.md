# Python — Week 1, Phase One: Core Logic & Collections

## Overview
A 4-day Python sprint focused on clean `def` function design, Pythonic list operations, slicing, comprehensions, and nested loops.

---

## Targeted Concepts & Daily Drills

### Day 1: Functions & Modular Logic
* **Focus:** `def` syntax, positional vs. keyword arguments, default values, and returning multiple values as tuples.

**Daily Exercises:**
1. Write a `calculate_final_price(base_price, tax_rate, discount_percent=0)` function that returns the final rounded price breakdown.
2. Build an `is_valid_password(password)` function that checks minimum length, uppercase letters, lowercase letters, and digits without using `re` (regex).

---

### Day 2: Lists, Slicing & Comprehensions
* **Focus:** Dynamic lists (`[]`), `.append()`, `.pop()`, slicing (`[::-1]`), and list comprehensions (`[x for x in items]`).

**Daily Exercises:**
1. Find the second-largest number in a list without using `sort()` or `sorted()`.
2. Remove duplicate values from a list while preserving the original order.

---

### Day 3: Loops & Nested Iteration
* **Focus:** `for` loops, `enumerate()`, `zip()`, `break`/`continue`, and nested loops over 2D lists.

**Daily Exercises:**
1. Scan a 2D list representing cinema seats (`0` = empty, `1` = booked) to find and print all adjacent empty seats.
2. Given two lists of numbers, use nested loops to find all pairs that add up to a target number.

---

## Day 4 Proof Project: Console ATM & Transaction Ledger
A Python command-line banking simulation built from scratch:
* **Collections:** Stores account balances and transaction logs inside Python lists.
* **Functions:** Separates deposits, withdrawals, balance checks, and mini-statements into modular `def` functions.
* **Loops:** Uses a `while` loop for the interactive `input()` menu and loops/comprehensions to filter transactions above a chosen amount.

---

## How to Run
```bash
python3 file_name.py
```
