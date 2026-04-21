# Java Competitor Tracking System

## Overview
The Java Competitor Tracking System is a desktop-based application developed using Java. It helps manage and track competitor information such as products, pricing, and strategies.

This project demonstrates object-oriented programming concepts, JDBC database connectivity, and CRUD operations using a MySQL database.

## Features
- Add new competitor details  
- View all competitors  
- Update competitor information  
- Delete competitor records  
- Store data using MySQL database  

## Technologies Used
- Java (Core Java)  
- JDBC (Java Database Connectivity)  
- MySQL  
- MySQL Connector/J  

## Project Structure
Java-Competitor-Tracking-System/
│
├── src/
│   ├── model/
│   ├── dao/
│   ├── util/
│   └── main/
│
├── lib/
│   └── mysql-connector-j.jar
│
└── README.md

## Setup Instructions

### 1. Requirements
- Java JDK 8 or above  
- MySQL Server  
- Java IDE (IntelliJ IDEA, Eclipse, or NetBeans)  

### 2. Database Setup
Run the following SQL commands:

CREATE DATABASE competitor_db;

USE competitor_db;

CREATE TABLE competitors (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    product VARCHAR(100),
    price DOUBLE,
    strategy TEXT
);

### 3. Configure Database Connection
Update your database connection in the code:

String url = "jdbc:mysql://localhost:3306/competitor_db";
String user = "root";
String password = "";

### 4. Add MySQL Connector
Add the MySQL Connector/J JAR file to your project libraries.

### 5. Run the Application
Compile and run:

javac Main.java  
java Main  

## Use Case
This system can be used to store competitor information, compare product pricing, and analyze strategies.

## Learning Outcomes
- Object-oriented programming in Java  
- JDBC and MySQL integration  
- CRUD operations  
- Real-world project structure  

## Future Improvements
- Add GUI using JavaFX or Swing  
- Add authentication system  
- Export reports (PDF/Excel)  

## Author
Your Name

## License
This project is for educational purposes only.
