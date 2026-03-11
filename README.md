
Movies Project

Project Description

MoviesProject is a simple Java Web Application developed using Servlets, HTML, CSS, and MySQL.
This project allows users to Add, View, Edit, and Delete movie details from a database.

It demonstrates CRUD operations (Create, Read, Update, Delete) using Java Servlets.


---

Technologies Used

Java

Servlets

HTML

CSS

MySQL

JDBC

Apache Tomcat Server

Eclipse IDE



---

Project Structure

MoviesProject
│
├── src/main/java/Movies
│   ├── AddServlet.java
│   ├── EditServlet.java
│   ├── DeleteServlet.java
│   ├── ViewServlet.java
│   └── DBConnection.java
│
├── src/main/webapp
│   ├── index.html
│   ├── style.css
│   ├── META-INF
│   └── WEB-INF


---

Features

Add new movie details

View movie list

Edit movie information

Delete movie records

Database connectivity using JDBC



---

How to Run the Project

Step 1: Install Required Software

Install Eclipse IDE

Install Apache Tomcat Server

Install MySQL


Step 2: Create Database

Create a database in MySQL:

CREATE DATABASE moviesdb;

Create table:

CREATE TABLE movies(
id INT PRIMARY KEY AUTO_INCREMENT,
name VARCHAR(100),
director VARCHAR(100),
year INT
);


---

Step 3: Configure Database Connection

Open DBConnection.java and update:

Database URL

Username

Password


Example:

jdbc:mysql://localhost:3306/moviesdb
username: root
password: yourpassword


---

Step 4: Run the Project

1. Import project into Eclipse


2. Add Tomcat Server


3. Run project on server


4. Open browser and go to:



http://localhost:8080/MoviesProject


---

Project Workflow

1. User opens index.html


2. User adds movie details


3. Data is sent to AddServlet


4. Servlet stores data in MySQL database


5. ViewServlet displays movie list


6. EditServlet updates movie details


7. DeleteServlet removes movie records




---

Author

Developed by: Shirisha Vangala
