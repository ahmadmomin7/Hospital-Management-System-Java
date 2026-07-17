# 🏥 Hospital Management System

## Overview

The Hospital Management System is a Java console-based application developed using JDBC and MySQL. It helps manage hospital operations by providing separate modules for departments, doctors, patients, and appointments. The application follows the DAO (Data Access Object) design pattern to perform database operations efficiently.

## Features

* Add, update, search, display, and delete departments.
* Add, update, search, display, and delete doctors.
* Search doctors by specialization.
* Update doctor consultation fees.
* Add, update, search, display, and delete patients.
* Book, update, search, display, and cancel appointments.
* Menu-driven console interface.
* Database connectivity using JDBC and MySQL.
* Uses PreparedStatement for secure SQL execution.

## Technologies Used

* Java
* JDBC
* MySQL
* Spring Tool Suite (STS)
* Object-Oriented Programming (OOP)

## Project Structure

```
src/
└── com/
    └── dkte/
        ├── Appointment.java
        ├── AppointmentDao.java
        ├── AppointmentDaoImpl.java
        ├── Department.java
        ├── DepartmentDao.java
        ├── DepartmentDaoImpl.java
        ├── Doctor.java
        ├── DoctorDao.java
        ├── DoctorDaoImpl.java
        ├── Patient.java
        ├── PatientDao.java
        ├── PatientDaoImpl.java
        ├── DbUtil.java
        └── Program.java
```

## Database

Create a MySQL database and import the required tables for:

* Department
* Doctor
* Patient
* Appointment

Update the database URL, username, and password in `DbUtil.java` before running the project.

## How to Run

1. Clone the repository.
2. Create the MySQL database.
3. Import the SQL tables.
4. Update the database credentials in `DbUtil.java`.
5. Run `Program.java`.
6. Use the menu to manage hospital records.

## Learning Outcomes

This project demonstrates:

* Java Object-Oriented Programming
* JDBC Connectivity
* CRUD Operations
* DAO Design Pattern
* MySQL Database Integration
* Exception Handling
* Menu-Driven Application Development

## Future Improvements

* Login and authentication
* Java Swing or JavaFX GUI
* Spring Boot REST API
* Web-based frontend
* Report generation
* Patient billing module

## Author

**Ahmad Momin**
