## 🎓 Student Management System (CLI-Based)

A simple **Java Console Application** that performs CRUD (Create, Read, Update, Delete) operations on student records using **MySQL Database** and **JDBC**.

---

## 🚀 Features

✅ Add a new student  
✅ View all students  
✅ Search student by Roll No  
✅ Update existing student details  
✅ Delete student record  
✅ Uses DAO pattern for clean database access  
✅ Database connection handled via MySQL JDBC

---

## 🧰 Tech Stack

- **Language:** Java  
- **Database:** MySQL  
- **Connector:** MySQL Connector/J (v9.5.0)  
- **IDE:** VS Code / IntelliJ IDEA  
- **JDK Version:** 17+

---

## 📂 Project Structure
StudentManagementSystem/
├── src/
│   ├── Main.java                 # Contains main menu & user interaction (CLI)
│   ├── Student.java              # Model class for student data
│   ├── StudentDAO.java           # Handles database operations (CRUD)
│   ├── DBconnection.java         # Manages MySQL database connection
│   └── utils/                    # (Optional) Helper utilities if any
│
├── lib/
│   └── mysql-connector-j-9.5.0.jar   # MySQL JDBC driver
│
├── bin/                         # Compiled .class files
│
├── .vscode/
│   └── settings.json             # VS Code project configuration
│
└── README.md                     # Project 
