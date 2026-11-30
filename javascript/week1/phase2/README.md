# JavaScript — Week 1, Phase Two: Data Modeling & Architecture

## Overview
A 4-day JavaScript sprint focused on object literals, destructuring, arrays of objects, and nested JSON-style data structures.

---

## Targeted Concepts & Daily Drills

### Day 5: Object Literals & Key-Value Lookups
* **Focus:** Object literals (`{}`), dot vs. bracket notation, `Object.keys()`, `Object.values()`, and object destructuring (`const { name } = obj`).

**Daily Exercises:**
1. Count how many times each word appears in a given sentence using a JavaScript object `{}` as a frequency map.
2. Build a `product` object with properties (`name`, `price`, `stock`) and methods to apply discounts and update stock levels.

---

### Day 6: Arrays of Objects
* **Focus:** Arrays of objects (`[{}, {}]`) paired with `.filter()`, `.find()`, and `.map()`.

**Daily Exercises:**
1. Store 6 student objects (`name`, `score`, `course`) in an array; write functions to return top scorers and group students by course.
2. Search an array of user objects by user ID using `.find()` and update their active status.

---

### Day 7: Nested Objects & Complex Loops
* **Focus:** Objects containing nested arrays of objects and multi-level traversal.

**Daily Exercises:**
1. Model a `playlist` object holding an array of `song` objects, and write a function using loops/`.reduce()` to calculate total runtime.
2. Traverse a nested company object (departments containing arrays of employee objects) to calculate total payroll per department.

---

## Day 8 Proof Project: Student Course & Grade Management System
A multi-entity Node.js console application validating nested data structures:
* **Data Modeling:** Models `student` and `course` entities using clean JavaScript objects.
* **Nested Collections:** Maintains a master array of students where each student object holds a nested `courses` array.
* **Functions & Nested Loops:** Enrolls students into courses, calculates GPAs, ranks the top 3 performers, and flags anyone failing a core subject.

---

## How to Run
```bash
node fileName.js
```
