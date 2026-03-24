📌 Project Title

Job Tracker Console Application

📖 Description

This is a Java-based console application that helps users manage job applications efficiently. It allows applicants to track job postings, apply for jobs, manage interviews, and maintain application status using CRUD operations with a MySQL database.

🚀 Features
👤 Applicant Management (Add, View, Update, Delete)
💼 Job Management
📄 Job Application Tracking
📅 Interview Scheduling
🗄️ Database Integration using MySQL
⚠️ Exception Handling (Custom Exceptions included)
🧱 Object-Oriented Design (OOP Concepts)
🔄 DAO Pattern for database operations
🛠️ Tech Stack
Java (Core Java, OOP)
MySQL (Database)
JDBC (Database Connectivity)
DAO Pattern
Exception Handling
📂 Project Structure
jobseeker/
│
├── src/main/java/jobseeker/
│   ├── Applicant.java
│   ├── ApplicantDAO.java
│   ├── Job.java
│   ├── JobDAO.java
│   ├── Application.java
│   ├── ApplicationDAO.java
│   ├── Interview.java
│   ├── InterviewDAO.java
│   ├── DBConnection.java
│   ├── JobTrackerApp.java
│   ├── JobTrackerException.java
│   └── RecordNotFoundException.java
│
├── WEB-INF/lib/
│   └── mysql-connector-j-9.0.0.jar
│
└── build/classes/
⚙️ Setup Instructions
1. Clone / Extract Project

Extract the ZIP and open in Eclipse / IntelliJ.

2. Setup MySQL Database

Create a database:

CREATE DATABASE jobtracker;

Create required tables (example):

CREATE TABLE applicant (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100)
);

CREATE TABLE job (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100),
    company VARCHAR(100)
);

(You can extend for application & interview tables.)

3. Configure DB Connection

Update DBConnection.java:

String url = "jdbc:mysql://localhost:3306/jobtracker";
String user = "root";
String password = "your_password";
4. Run Application

Run:

JobTrackerApp.java
📌 Usage
Add new applicants
Add job listings
Apply for jobs
Track interview schedules
View and manage records
⚠️ Exception Handling
JobTrackerException → General custom exception
RecordNotFoundException → When data is missing
📈 Future Enhancements
GUI (JavaFX / Web)
Resume upload feature
Email notifications
AI-based job recommendations
