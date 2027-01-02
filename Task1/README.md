# Task 1 – Student Marks Management System

## Overview
A Java console application for managing student records and marks. It lets the user add students, view saved records, and search for a student using their ID.

A browser-based demonstration is also included in this folder.

## Features
- Add a student with a unique positive ID and name.
- Enter marks for five subjects: Maths, Python, Java, DSA, and DBMS.
- Validate IDs and marks (each mark must be between 0 and 100).
- View all student records.
- Search for a student by ID.
- Calculate and display the total and average marks.

## Technologies
- Java 17+
- Java Collections (ArrayList)
- Scanner for console input
- HTML, CSS, and JavaScript for the browser demonstration

## Project Files
- Student Marks/StudentMarks.java – Java marks-management application.
- Student Mark/StudentManagementSystem.java – an additional console implementation with add, view, and search operations.
- index.html, style.css, script.js – browser-based student marks interface.

## Run the Java Application
From the repository root:

```bash
cd "Task1/Student Marks"
javac StudentMarks.java
java StudentMarks
```

## Run the Browser Demonstration
Open Task1/index.html in a modern web browser. No server or additional package installation is required.

## How It Works
1. Choose Add and enter a unique student ID and name.
2. Enter marks for all five subjects.
3. Choose View to display the student records.
4. Choose Search and enter an ID to find a specific student.
5. Choose Exit to close the console application.

The total is the sum of the five subject marks. The average is the total divided by five.

## Validation
- Student IDs must be positive whole numbers and must not be duplicated.
- Student names accept alphabetic characters, spaces, and periods.
- Subject marks must be whole numbers from 0 to 100.

## Notes
The Java console application stores records in an in-memory ArrayList. The browser demonstration also keeps records in memory, so data is cleared when the application is restarted or the page is refreshed. No database persistence is configured.