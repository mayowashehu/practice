# Java — Week 1, Phase One: Core Logic & Collections

## Overview
A 4-day Java sprint focused on strict typing, modular method design, fixed/dynamic collections, and multi-dimensional iteration.

---

## Targeted Concepts & Daily Drills

### Day 1: Methods & Modular Logic
* **Focus:** Method signatures, strict return types, method overloading, `void` vs. typed returns, and scope.

**Daily Exercises:**
1. Write overloaded `calculateFinalPrice` methods that take a base price, tax rate, and optional discount percentage, returning the final price breakdown.
2. Build an `isValidPassword(String password)` method that checks minimum length, uppercase letters, lowercase letters, and digits without using regex.

---

### Day 2: 1D Arrays & `ArrayList`
* **Focus:** Fixed-size arrays (`int[]`, `.length`) vs. dynamic `ArrayList<Type>` (`.add()`, `.get()`, `.set()`, `.remove()`, `.size()`).

**Daily Exercises:**
1. Find the second-largest number in an `int[]` array without using `Arrays.sort()`.
2. Remove duplicate values from an `ArrayList<Integer>` while preserving the original insertion order.

---

### Day 3: Loops & 2D Matrix Traversal
* **Focus:** Standard index `for` loops, enhanced `for-each` loops, 2D array iteration (`matrix[row][col]`), `break`, and `continue`.

**Daily Exercises:**
1. Scan a 2D `int[][]` array representing cinema seats (`0` = empty, `1` = booked) to find and print all adjacent empty seats.
2. Given two `int[]` arrays, use nested loops to find all pairs that add up to a specific target number.

---

## Day 4 Proof Project: Console ATM & Transaction Ledger
A command-line banking simulation built in Java:
* **Collections:** Stores account balances and transaction logs inside `ArrayList` collections.
* **Methods:** Separates deposits, withdrawals, balance checks, and mini-statements into modular static/instance methods.
* **Loops:** Uses a `while` loop for the interactive `Scanner` menu and `for` loops to filter transactions above a chosen amount.

---

## How to Run
```bash
javac FileName.java && java FileName
```
