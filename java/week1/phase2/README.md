# Java — Week 1, Phase Two: Data Modeling & Architecture

## Overview
A 4-day Java sprint focused on Object-Oriented Programming (OOP), custom classes, key-value `HashMap` lookups, and nested collections.

---

## Targeted Concepts & Daily Drills

### Day 5: Classes, Objects & `HashMap`
* **Focus:** Custom classes, constructors, `this` keyword, getters/setters, and `HashMap<K, V>` (`.put()`, `.get()`, `.containsKey()`).

**Daily Exercises:**
1. Count how many times each word appears in a given `String` sentence using a `HashMap<String, Integer>`.
2. Build a `Product` class with private fields (`name`, `price`, `stock`), a constructor, and methods to apply discounts and update stock levels.

---

### Day 6: Collections of Objects
* **Focus:** `ArrayList<CustomObject>` iteration, searching by field values, and updating object state.

**Daily Exercises:**
1. Store 6 `Student` objects (`name`, `score`, `course`) in an `ArrayList<Student>`; write methods to return top scorers and group students by course.
2. Search an `ArrayList<User>` by user ID and toggle their active status.

---

### Day 7: Nested Objects & Complex Loops
* **Focus:** Classes containing an `ArrayList` of another class and multi-level object traversal.

**Daily Exercises:**
1. Model a `Playlist` class holding an `ArrayList<Song>`, and write a method using loops to calculate total playlist runtime.
2. Traverse a nested `Company` structure (`Department` objects containing `ArrayList<Employee>`) to calculate total payroll per department.

---

## Day 8 Proof Project: Student Course & Grade Management System
A multi-class Java console application validating complex data relationships:
* **Data Modeling:** Models `Student` and `Course` entities using custom Java classes.
* **Nested Collections:** Stores students in a master `ArrayList<Student>` where each student holds a nested `ArrayList<Course>`.
* **Methods & Nested Loops:** Enrolls students into courses, calculates GPAs, ranks the top 3 performers, and flags anyone failing a core subject.

---

## How to Run
```bash
javac Main.java && java Main
```
