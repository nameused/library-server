-- 数据库建表脚本
CREATE DATABASE IF NOT EXISTS library_db CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE library_db;

CREATE TABLE IF NOT EXISTS users (
  id BIGINT PRIMARY KEY,
  username VARCHAR(100) UNIQUE,
  password VARCHAR(255),
  name VARCHAR(255),
  role VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS books (
  id BIGINT PRIMARY KEY,
  title VARCHAR(255),
  author VARCHAR(255),
  isbn VARCHAR(100),
  total_count INT,
  available_count INT
);

CREATE TABLE IF NOT EXISTS borrows (
  id BIGINT PRIMARY KEY,
  user_id BIGINT,
  book_id BIGINT,
  borrow_time DATETIME,
  return_time DATETIME,
  status VARCHAR(50)
);
