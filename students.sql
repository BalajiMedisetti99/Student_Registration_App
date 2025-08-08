-- Create Database
CREATE DATABASE IF NOT EXISTS student;

-- Use the database
USE student;

-- Create Table
CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    course VARCHAR(100) NOT NULL
);
