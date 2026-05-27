# Week 1 Java — STEM OPT Training (Hashclick)

## Overview

This repository contains Week 1 deliverables for the STEM OPT training program at Hashclick.
It includes 10 Java coding problems covering arrays, strings, and hashmaps, plus a full CRUD console application.

---

## Project Structure

```
WeekOneJava/
├── src/
│   ├── coding/
│   │   ├── FindMax.java              # Problem 1
│   │   ├── ReverseString.java        # Problem 2
│   │   ├── PalindromeCheck.java      # Problem 3
│   │   ├── FindDuplicates.java       # Problem 4
│   │   ├── TwoSum.java               # Problem 5
│   │   ├── CharFrequency.java        # Problem 6
│   │   ├── FirstUniqueChar.java      # Problem 7
│   │   ├── MergeSortedArrays.java    # Problem 8
│   │   ├── ArrayIntersection.java    # Problem 9
│   │   └── GroupAnagrams.java        # Problem 10
│   └── crud/
│       ├── Main.java                 # Entry point
│       ├── Student.java              # Student model
│       └── StudentManager.java       # CRUD logic
└── README.md
```

---

## Coding Problems (10)

Each problem has its own file with a `main` method and can be run independently.

| # | File | Problem | Topic |
|---|------|---------|-------|
| 1 | `FindMax.java` | Find maximum element in an array | Arrays |
| 2 | `ReverseString.java` | Reverse a string | Strings |
| 3 | `PalindromeCheck.java` | Check if a string is a palindrome | Strings |
| 4 | `FindDuplicates.java` | Find duplicates in an array | Arrays + HashSet |
| 5 | `TwoSum.java` | Two Sum — return indices of pair | Arrays + HashMap |
| 6 | `CharFrequency.java` | Count character frequency | Strings + HashMap |
| 7 | `FirstUniqueChar.java` | First non-repeating character | Strings + HashMap |
| 8 | `MergeSortedArrays.java` | Merge two sorted arrays | Arrays |
| 9 | `ArrayIntersection.java` | Intersection of two arrays | Arrays + HashSet |
| 10 | `GroupAnagrams.java` | Group anagrams together | Strings + HashMap |

### How to Compile All

```bash
cd src
javac coding/*.java
```

### How to Run Each Problem

```bash
java coding.FindMax
java coding.ReverseString
java coding.PalindromeCheck
java coding.FindDuplicates
java coding.TwoSum
java coding.CharFrequency
java coding.FirstUniqueChar
java coding.MergeSortedArrays
java coding.ArrayIntersection
java coding.GroupAnagrams
```

---

## CRUD Console Application — Student Management System

A menu-driven console app to manage student records using in-memory storage.

### Features

- **Create** — Add a new student (name, email, course)
- **Read** — View all students or search by ID
- **Update** — Modify student details
- **Delete** — Remove a student by ID

### How to Run

```bash
cd src
javac crud/*.java
java crud.Main
```

### Sample Output

```
==============================
  Student Management System  
==============================

--- Menu ---
1. Add Student
2. View All Students
3. View Student by ID
4. Update Student
5. Delete Student
6. Exit
```

---

## Requirements

- Java 17 or higher
- No external dependencies (uses only Java standard library)

---

## Author

**Arun Gampala**  
STEM OPT Training — Week 1  
Hashclick Solutions
