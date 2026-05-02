# 🎓 Student Management System (Java + MySQL)

A simple **desktop CRUD application** built using **Java Swing and JDBC** to manage student records.

---

## 🚀 Features

* ➕ Add Student
* 📋 View All Students in Table
* 🔄 Auto-refresh after insert
* 🗄️ MySQL Database Integration
* 🎨 Clean Swing UI

---

## 🛠️ Tech Stack

* Java (Swing)
* JDBC
* MySQL (XAMPP)
* VS Code

---

## 📂 Project Structure

```
student-management/
│
├── lib/
│   └── mysql-connector-j-9.7.0.jar
│
├── src/
│   ├── Student.java
│   ├── StudentDAO.java
│   ├── StudentUI.java
│   └── DBConnection.java
│
└── README.md
```

---

## ⚙️ Database Setup

### 1. Start XAMPP

* Start **Apache**
* Start **MySQL**

---

### 2. Open phpMyAdmin

```
http://localhost/phpmyadmin
```

---

### 3. Create Database

```sql
CREATE DATABASE student_db;
```

---

### 4. Create Table

```sql
CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    course VARCHAR(50)
);
```

---

## ▶️ How to Run

### 1. Open Terminal inside project folder

---

### 2. Compile

```bash
javac -d . -cp ".;lib/mysql-connector-j-9.7.0.jar" src/*.java
```

---

### 3. Run

```bash
java -cp ".;lib/mysql-connector-j-9.7.0.jar" StudentUI
```

---

## ⚠️ Important Notes

* Make sure **MySQL is running**
* Default DB credentials:

```text
Username: root  
Password: (empty)
```

---

## 📸 Screenshot

(Add your app screenshot here)

---

## 👨‍💻 Author

**Tharu**

---

## ⭐ Future Improvements

* ✏️ Edit student
* ❌ Delete student
* 🔍 Search feature
* 📊 Statistics / count
* 🎨 Improved UI design

---
