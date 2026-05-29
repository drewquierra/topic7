# Topic 7 - Practice Exercise: JavaFX + JDBC + PostgreSQL

---

## Overview

A Student Record Management System built using JavaFX, SceneBuilder, and PostgreSQL. Performs full CRUD operations (Create, Read, Update, Delete) through a GUI connected to a PostgreSQL database via JDBC.

---

## Project Structure

```text
src
└── main
     ├── java
     │    └── com
     │         └── ceems
     │              └── studentmanagementsystem
     │                   ├── Launcher.java
     │                   ├── MainApp.java
     │                   ├── Controller.java
     │                   ├── Student.java
     │                   ├── YearLevel.java
     │                   └── DBConnection.java
     └── resources
          └── com
               └── ceems
                    └── studentmanagementsystem
                         ├── main.fxml
                         └── style.css
```

---

## Database Setup

```sql
CREATE DATABASE studentdb;

CREATE TABLE students (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100),
    course VARCHAR(50),
    year_level VARCHAR(20)
);
```

---

## Sample Student Records

| ID | Name | Course | Year Level |
|----|------|---------|-------------|
| 1 | Drew Quierra | BSIT | 2nd Year |
| 2 | Don Eleuterio | BSME | 2nd Year |
| 3 | Johann Ravalo | BSIS | 2nd Year |
| 4 | Sofia De Guzman | BMMA | 2nd Year |

---

## Features

- Add new student records
- Display student records in a TableView
- Update existing student information
- Delete selected student records
- Clear input fields
- PostgreSQL database integration using JDBC
