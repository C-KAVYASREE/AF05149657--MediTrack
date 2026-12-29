# 🏥 MediTrack – Hospital Patient Management System

## 📌 Project Overview

**MediTrack** is a Java-based Hospital Patient Management System developed using JDBC and MySQL. The application provides a simple and efficient way to manage patient records through a menu-driven console interface.

The system allows users to add, view, update, delete, and search patient information stored in a MySQL database.

It uses **Java Database Connectivity (JDBC)** to establish communication between the Java application and the MySQL database, enabling efficient data storage and retrieval.

## 🎯 Project Objectives

- Develop a simple patient management system using Java.
- Connect Java applications with MySQL using JDBC.
- Perform CRUD (Create, Read, Update, Delete) operations.
- Store and manage patient information systematically.
- Implement patient search functionality.
- Understand database connectivity and SQL operations.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| MySQL | Database management |
| JDBC | Database connectivity |
| SQL | Database operations |
| Scanner Class | User input handling |
| PreparedStatement | Secure parameterized SQL queries |

## ✨ Key Features

### 1. Add Patient
Allows users to register new patients by entering:
- Patient Name
- Age
- Gender
- Disease
- Doctor Name
- Admission Date

The patient details are inserted into the MySQL database.

### 2. View Patients
Displays all registered patient records from the database, including:
- Patient ID
- Name
- Age
- Gender
- Disease
- Doctor
- Admission Date

If no patient records are available, the system displays an appropriate message.

### 3. Update Patient
Allows users to update the disease information of an existing patient using their unique Patient ID.

### 4. Delete Patient
Allows users to delete a patient record from the database by entering the Patient ID.

### 5. Search Patient
Enables users to search for a patient using their name and displays the matching patient information.

### 6. Exit
Provides an option to safely exit the application and close the database connection.

## 🗄️ Database Design

**Database Name:** `meditrack`

**Table Name:** `patient`

### Patient Table Structure

| Column Name | Data Type | Description |
|---|---|---|
| id | INT | Patient ID (Primary Key) |
| name | VARCHAR | Patient Name |
| age | INT | Patient Age |
| gender | VARCHAR | Patient Gender |
| disease | VARCHAR | Patient Disease |
| doctor | VARCHAR | Assigned Doctor |
| admit_date | DATE | Admission Date |

### SQL Table Creation

```sql
CREATE DATABASE meditrack;

USE meditrack;

CREATE TABLE patient (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    gender VARCHAR(20),
    disease VARCHAR(100),
    doctor VARCHAR(100),
    admit_date DATE
);
```

## ⚙️ Application Menu

The application provides the following menu-driven options:

```text
       --- MediTrack Menu ---

       1. Add Patient
       2. View Patients
       3. Update Patient
       4. Delete Patient
       5. Search Patient
       6. Exit

       Enter choice:
```

## 🔄 System Workflow

1. Start the Java application.
2. Load the MySQL JDBC driver.
3. Establish a connection with the MediTrack database.
4. Display the main menu.
5. Select the required patient management operation.
6. Execute the corresponding SQL query.
7. Display the operation result.
8. Return to the main menu.
9. Exit the application and close the database connection.


```

### Step 1: Create the Database

Open MySQL Workbench or MySQL Command Line and execute the SQL database and table creation commands provided above.

### Step 2: Configure Database Connection

Update the database credentials in the Java source file:

```java
static final String URL = "jdbc:mysql://localhost:3306/meditrack";
static final String USER = "root";
static final String PASS = "your_password";
```

Replace `your_password` with your MySQL password.

### Step 3: Add MySQL JDBC Driver

Download the MySQL Connector/J JDBC driver and add the JAR file to your project's classpath.

### Step 4: Compile the Java Program

```bash
javac -cp ".;mysql-connector-j.jar" MediTrack.java
```

### Step 5: Run the Application

```bash
java -cp ".;mysql-connector-j.jar" MediTrack
```

**Note:** The above classpath commands use Windows syntax. On Linux or macOS, replace the semicolon (`;`) with a colon (`:`).

## 📁 Project Structure

```text
MediTrack/
│
├── MediTrack.java
│
├── mysql-connector-j.jar
│
├── database/
│   └── meditrack.sql
│
└── README.md
```

## 📚 Concepts Implemented

- Object-oriented programming fundamentals
- Java JDBC connectivity
- MySQL database integration
- SQL CRUD operations
- PreparedStatement
- ResultSet and Statement
- Exception handling
- Menu-driven programming
- User input handling using Scanner

## 🔮 Future Enhancements

- Add patient medical history management.
- Implement doctor and appointment management.
- Add patient ID-based record retrieval.
- Introduce user authentication and login functionality.
- Develop a graphical user interface using Java Swing or JavaFX.
- Add input validation and improved exception handling.
- Implement role-based access for administrators and hospital staff.

## 📝 Conclusion

MediTrack is a simple and effective patient management application developed using Java, JDBC, and MySQL.

The project demonstrates how Java applications can interact with relational databases to perform essential CRUD operations. It provides practical experience in database connectivity, SQL query execution, exception handling, and structured application development.

This project serves as a foundation for developing more advanced hospital management systems.

---



**Disclaimer:** MediTrack is an educational project intended to demonstrate basic patient record management and database connectivity. It is not a production-ready hospital information system.
