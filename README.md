# student-management-system-java
Core Java, JDBC, MySQL and javaSwing CRUD application
# 🎓 Student Management System (Java + MySQL)

A desktop CRUD application built using Java Swing and JDBC with MySQL.

---

## 🚀 Features

- ➕ Add Student
- 📋 View Students in Table
- ✏️ Update Student
- ❌ Delete Student
- 🔍 Search Students
- 📊 Total Student Count

---

## 🛠️ Tech Stack

- Java (Core)
- JDBC
- MySQL
- Swing (GUI)

---

## 📂 Project Structure
student-management/
├── src/
├── lib/
└── README.md

---

## ⚙️ How to Run

### 1. Database Setup

```sql
CREATE DATABASE student_db;

USE student_db;

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    course VARCHAR(100)
);
