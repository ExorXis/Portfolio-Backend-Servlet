# Portfolio Backend – Java Servlet + JDBC

This is the backend part of my personal portfolio website. It handles the **contact form submissions** using **Java Servlets** and stores them in a **MySQL database** via **JDBC**.


## 🛠️ Technologies Used
- Java Servlets (Jakarta EE)
- JDBC (Java Database Connectivity)
- MySQL
- Apache Tomcat (for local server)
- HTML (for the contact form)


## 📌 Features
- Handles form data (name, email, message)
- Stores submissions in a MySQL table
- Demonstrates basic Java web backend logic using Servlets and JDBC


## 💾 Database Setup

Create a table using the following SQL:

CREATE TABLE contact_messages (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    message TEXT
);