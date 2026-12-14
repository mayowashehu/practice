Java — Week 1, Phase Two: Data Modeling & Architecture


Overview

A 4-day Java sprint focused on Object-Oriented Programming (OOP), custom classes, key-value HashMap lookups, and nested collections. Each day concludes with a Synthesis Challenge that merges all concepts practiced that day into a single mini-system.

Targeted Concepts & Daily Drills


Day 5: Classes, Objects & HashMap

• Focus: Custom classes, constructors, this keyword, getters/setters, and HashMap<K, V> (.put(), .get(), .containsKey()).
Daily Drills:
1. Word Frequency Counter: Count how many times each word appears in a given String sentence using a HashMap<String, Integer>.
2. Product Modeling: Build a Product class with private fields (name, price, stock), a constructor, and methods to apply discounts and update stock levels.
Day 5 Synthesis Challenge — Mini Store Inventory:
• Combine Product and HashMap<String, Product> into a StoreInventory manager. Map product names to Product objects to prevent duplicate entries, restock items by name, apply item-level discounts, and print a full store catalog.

Day 6: Collections of Objects

• Focus: ArrayList<CustomObject> iteration, searching by field values, and updating object state.
Daily Drills:
1. Student Roster & Filtering: Store 6 Student objects (name, score, course) in an ArrayList<Student>; write methods to return top scorers and group students by course.
2. User Status Manager: Search an ArrayList<User> by user ID and toggle their active status.
Day 6 Synthesis Challenge — Campus Access & Honors Portal:
• Merge Student and User logic into a single ArrayList<Member> (or StudentAccount with id, name, course, score, and isActive). Build a portal that searches accounts by ID to toggle active status, filters out inactive accounts, and ranks only active top scorers per course.

Day 7: Nested Objects & Complex Loops

• Focus: Classes containing an ArrayList of another class and multi-level object traversal.
Daily Drills:
1. Music Playlist Engine: Model a Playlist class holding an ArrayList<Song>, and write a method using loops to calculate total playlist runtime.
2. Corporate Payroll Traversal: Traverse a nested Company structure (Department objects containing ArrayList<Employee>) to calculate total payroll per department.
Day 7 Synthesis Challenge — Media Network & Studio Tracker:
• Build a multi-level RecordLabel class containing an ArrayList<Artist>, where each Artist holds an ArrayList<Album> (or Playlist of Song objects with stream counts/royalties). Traverse all three levels using nested loops to calculate total catalog runtime and total royalty payouts per artist.

Day 8 Proof Project: Student Course & Grade Management System

A multi-class Java console application validating complex data relationships:
• Data Modeling: Models Student and Course entities using custom Java classes.
• Nested Collections: Stores students in a master ArrayList<Student> where each student holds a nested ArrayList<Course>.
• Methods & Nested Loops: Enrolls students into courses, calculates GPAs, ranks the top 3 performers, and flags anyone failing a core subject.

Project Structure & How to Run

bash
# Compile and run any daily drill or synthesis challenge
javac FileName.java && java FileName
Use code with caution.