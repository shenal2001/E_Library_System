-- E-Library Database Setup Script
-- This script will drop existing tables and recreate them.
-- It can be run multiple times safely.

-- Drop tables in reverse order of dependency to avoid foreign key errors
DROP TABLE borrowed_books;
DROP TABLE books;
DROP TABLE users;
DROP TABLE roles;

-- Create Roles Table
CREATE TABLE roles (
    role_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY(START WITH 1, INCREMENT BY 1),
    role_name VARCHAR(50) NOT NULL UNIQUE
);

-- Create Users Table
CREATE TABLE users (
    user_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY(START WITH 1, INCREMENT BY 1),
    name VARCHAR(255) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    password VARCHAR(255) NOT NULL,
    employee_id VARCHAR(50) UNIQUE,
    nic VARCHAR(20) UNIQUE,
    role_id INT NOT NULL,
    CONSTRAINT fk_role FOREIGN KEY (role_id) REFERENCES roles(role_id)
);

-- Create Books Table
CREATE TABLE books (
    book_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY(START WITH 1, INCREMENT BY 1),
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    genre VARCHAR(100),
    copies_available INT NOT NULL CHECK (copies_available >= 0)
);

-- Create Borrowed Books Table
CREATE TABLE borrowed_books (
    borrow_id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY(START WITH 1, INCREMENT BY 1),
    user_id INT NOT NULL,
    book_id INT NOT NULL,
    borrow_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE,
    CONSTRAINT fk_user_borrow FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_book_borrow FOREIGN KEY (book_id) REFERENCES books(book_id) ON DELETE CASCADE
);


-- Insert Sample Data
INSERT INTO roles (role_name) VALUES ('Librarian'), ('Member');

INSERT INTO users (name, phone, password, employee_id, nic, role_id) 
VALUES 
('Admin Lisa', '0112345678', 'admin123', 'EMP001', NULL, 1),
('Admin User', '0123456789', 'admin', 'admin', NULL, 1),
('John Doe', '0771234567', 'john@123', NULL, '951234567V', 2);

INSERT INTO books (title, author, genre, copies_available) 
VALUES 
('The Lord of the Rings', 'J.R.R. Tolkien', 'Fantasy', 3),
('Pride and Prejudice', 'Jane Austen', 'Romance', 5),
('1984', 'George Orwell', 'Dystopian', 2),
('To Kill a Mockingbird', 'Harper Lee', 'Fiction', 0);