CREATE DATABASE quizapp;
USE quizapp;

CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100),
  score INT
);
select * from users;