# Course Portal

A command-driven Java application for managing student records across multiple courses.
Each course roster is stored as a custom singly linked list, kept sorted by student ID.

## Features
- **Add / delete records.** Students are inserted in sorted order by ID; deleting an ID removes the student from every course they're in.
- **Search** by student ID or by first and last name (case-insensitive) across all courses.
- **Automatic grading.** Final grade is weighted (Exam 1 30%, Exam 2 30%, Final Exam 40%), with a letter grade on a standard 10-point scale.
- **Class statistics** for one course or all courses: total records, average, highest and lowest score, and letter-grade distribution.

## Project Structure
| File | Purpose |
|------|---------|
| `Main.java` | Reads input, parses commands, and prints results |
| `FSCcourseRoster.java` | Linked list for one course: sorted insert, delete, search, print |
| `Student.java` | Linked list node holding one student's record and grade calculation |

## How to Run
```bash
javac *.java
java Main < input.txt
```

## Input Format
The first line is the number of courses, followed by one course number per line, then commands:

```
2
CSC2100
CSC2290
ADDRECORD CSC2100 1001 Jane Doe 90 85 95
ADDRECORD CSC2290 1002 John Smith 72 80 68
SEARCHBYID 1001
DISPLAYSTATS ALL
DISPLAYSTUDENTS CSC2100
QUIT
```

## Commands
| Command | Description |
|---------|-------------|
| `ADDRECORD course ID first last exam1 exam2 final` | Add a student to a course |
| `DELETERECORD ID` | Remove a student from all courses |
| `SEARCHBYID ID` | Show a student's records by ID |
| `SEARCHBYNAME first last` | Show a student's records by name |
| `DISPLAYSTATS course\|ALL` | Show grade statistics |
| `DISPLAYSTUDENTS course\|ALL` | Print the roster(s) |
| `QUIT` | Exit the program |

## Concepts Used
Singly linked lists, sorted insertion, linear search, object-oriented design, and command parsing in Java.
