CREATE DATABASE studentdb;

USE studentdb;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    course VARCHAR(100) NOT NULL
);

INSERT INTO students (name, age, course) VALUES
('Gopinath', 21, 'Computer Science'),
('Arun', 22, 'Information Technology'),
('Priya', 20, 'Artificial Intelligence');
