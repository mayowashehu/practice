# Python — Week 1, Phase Two: Data Modeling & Architecture

## Overview
A 4-day Python sprint focused on dictionaries, custom classes (`__init__`), lists of dictionaries/objects, and nested structure traversal.

---

## Targeted Concepts & Daily Drills

### Day 5: Dictionaries & Python Classes
* **Focus:** Dictionaries (`{}`), `.get()`, `.items()`, `.keys()`, and custom classes (`class Name:` with `def __init__(self):`).

**Daily Exercises:**
1. Count how many times each word appears in a given sentence using a Python dictionary `{}`.
2. Build a `Product` class with attributes (`name`, `price`, `stock`) and methods to apply discounts and update stock levels.

---

### Day 6: Lists of Dictionaries & Objects
* **Focus:** Lists of dictionaries/objects combined with list comprehensions and generator expressions.

**Daily Exercises:**
1. Store 6 student dictionaries/objects (`name`, `score`, `course`) in a list; write functions to return top scorers and group students by course.
2. Search a list of user dictionaries/objects by user ID and update their active status.

---

### Day 7: Nested Structures & Complex Loops
* **Focus:** Nested dictionaries/objects containing lists of child objects and multi-level traversal.

**Daily Exercises:**
1. Model a `Playlist` object/dictionary holding a list of `Song` items, and write a function using loops to calculate total runtime.
2. Traverse a nested company structure (departments containing lists of employees) to calculate total payroll per department.

---

## Day 8 Proof Project: Student Course & Grade Management System
A multi-entity Python console application validating complex data relationships:
* **Data Modeling:** Models `Student` and `Course` entities using Python classes or structured dictionaries.
* **Nested Collections:** Stores students in a master list where each student holds a nested list of enrolled courses and scores.
* **Functions & Nested Loops:** Enrolls students into courses, calculates GPAs, ranks the top 3 performers, and flags anyone failing a core subject.

---

## How to Run
```bash
python3 file_name.py
```
