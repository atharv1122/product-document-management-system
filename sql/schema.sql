CREATE DATABASE IF NOT EXISTS pdms_db;
USE pdms_db;

CREATE TABLE IF NOT EXISTS products (
    product_id   INT PRIMARY KEY,
    product_name VARCHAR(100) NOT NULL,
    category     VARCHAR(50)  NOT NULL,
    version      VARCHAR(20)  NOT NULL
);
