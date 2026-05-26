# Mini Bug Tracker Console App

A console-based Java application developed as part of the Day 6 Integrated Assessment.

# Features and Their Work

## 1. Add Bug

Allows the user to create and store bug details such as:
- Bug ID
- Title
- Assigned Person
- Severity
- Status

The bug is:
- stored temporarily in memory using ArrayList
- stored permanently in PostgreSQL database using JDBC

---

## 2. Add Task

Allows the user to create tasks with:
- Task ID
- Title
- Assigned Person
- Estimated Hours

Tasks are stored in memory using ArrayList.

---

## 3. View All Issues

Displays:
- All tasks stored in memory
- All bugs stored in PostgreSQL database

Helps users track current tasks and bugs.

---

## 4. Update Bug Status

Updates the status of an existing bug in PostgreSQL database.

Example:
- Open → In Progress
- In Progress → Resolved

Uses JDBC UPDATE query.

---

## 5. Delete Bug

Deletes a bug from PostgreSQL database using bug ID.

## Technologies Used

- Java
- OOP Concepts
- Inheritance
- Exception Handling
- JDBC
- PostgreSQL
- Maven

## Package Structure

src/main/java/

├── main/

├── models/

├── exceptions/

├── services/

├── dao/

└── util/

## Database Setup

Create database:

```sql
CREATE DATABASE bugtracker;
Create table:
CREATE TABLE bugs (
    id INT PRIMARY KEY,
    title VARCHAR(100),
    severity VARCHAR(50),
    assigned_to VARCHAR(100),
    status VARCHAR(50)
);

Menu
===== Bug Tracker Menu =====

1. Add Bug
2. Add Task
3. View All Issues
4. Update Bug Status
5. Delete Bug
6. Exit