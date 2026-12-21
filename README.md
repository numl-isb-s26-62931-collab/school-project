# School Record System

A simple Java Swing desktop application for managing student and teacher records, built as a school project.

## Features

- Login screen (demo login: `admin` / `1234`)
- Add student records with marks and automatic grade calculation
- Add teacher records with subject
- View all records in a table
- Search records by name
- Delete selected records
- Live statistics: student count, teacher count, and average marks

## Concepts Used

- Object-oriented programming: inheritance, abstract classes, interfaces
- `ArrayList` for storing records
- Java Swing for the graphical user interface
- Exception handling for numeric input validation

## Project Structure

| File | Purpose |
| --- | --- |
| `Main.java` | Application entry point |
| `LoginFrame.java` | Login window |
| `MainFrame.java` | Dashboard for managing records |
| `School.java` | Stores and manages records |
| `Person.java` | Abstract base class for students and teachers |
| `Student.java` | Student record with marks and grade |
| `Teacher.java` | Teacher record with subject |
| `Displayable.java` | Interface with school name and `getDetails()` |
| `logo.png` | Logo shown on the login screen |

## How to Run

Requires Java (JDK 8 or newer).

```bash
javac *.java
java Main
```

Run the commands from the project folder so that `logo.png` is found.
