# JavaScript — Week 1, Phase One: Core Logic & Collections

## Overview
A 4-day JavaScript sprint focused on modern ES6+ functions, dynamic array manipulation, higher-order array methods, and nested iteration.

---

## Targeted Concepts & Daily Drills

### Day 1: Functions & Modular Logic
* **Focus:** Function declarations, arrow functions (`=>`), default parameters, and callbacks.

**Daily Exercises:**
1. Write a `calculateFinalPrice(basePrice, taxRate, discountPercent = 0)` function that returns the final rounded price breakdown.
2. Build an `isValidPassword(password)` function that checks minimum length, uppercase letters, lowercase letters, and numbers without using regex.

---

### Day 2: 1D Arrays & Higher-Order Methods
* **Focus:** Dynamic arrays (`[]`), mutators (`.push()`, `.pop()`, `.splice()`), and higher-order methods (`.map()`, `.filter()`, `.find()`).

**Daily Exercises:**
1. Find the second-largest number in an array without using `.sort()`.
2. Remove duplicate values from an array while keeping the original order intact.

---

### Day 3: Loops & Nested Array Traversal
* **Focus:** Standard `for` loops, `for...of`, `.forEach()`, and nested 2D array iteration.

**Daily Exercises:**
1. Scan a 2D array representing cinema seats (`0` = empty, `1` = booked) to find and print all adjacent empty seats.
2. Given two arrays of numbers, use nested loops to find all pairs that add up to a target number.

---

## Day 4 Proof Project: Console ATM & Transaction Ledger
A Node.js command-line banking simulation built from scratch:
* **Collections:** Stores account balances and transaction logs inside JavaScript arrays.
* **Functions:** Separates deposits, withdrawals, balance checks, and mini-statements into modular functions.
* **Loops & Filters:** Keeps the CLI prompt active until exit and uses loops/`.filter()` to display transactions above a chosen amount.

---

## How to Run
```bash
node fileName.js
```
