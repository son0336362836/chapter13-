-- Script tao database MySQL cho bai tap Chapter 12 (Murach's Java Servlets and JSP)
CREATE DATABASE IF NOT EXISTS murach;
USE murach;

CREATE TABLE IF NOT EXISTS User (
    UserID INT NOT NULL AUTO_INCREMENT,
    Email VARCHAR(100) NOT NULL UNIQUE,
    FirstName VARCHAR(50) NOT NULL,
    LastName VARCHAR(50) NOT NULL,
    PRIMARY KEY (UserID)
);

INSERT IGNORE INTO User (Email, FirstName, LastName) VALUES
    ('jsmith@gmail.com', 'John', 'Smith'),
    ('andi@murach.com', 'Andrea', 'Steelman'),
    ('joelmurach@yahoo.com', 'Joel', 'Murach');

CREATE TABLE IF NOT EXISTS Product (
    ProductID INT NOT NULL AUTO_INCREMENT,
    ProductCode VARCHAR(10) NOT NULL UNIQUE,
    ProductDescription VARCHAR(150) NOT NULL,
    ProductPrice DECIMAL(7,2) NOT NULL,
    PRIMARY KEY (ProductID)
);

INSERT IGNORE INTO Product (ProductCode, ProductDescription, ProductPrice) VALUES
    ('8601', '86 (the band) - True Life Songs and Pictures', 14.95),
    ('pf01', 'Paddlefoot - The First CD', 12.95),
    ('pf02', 'Paddlefoot - The Second CD', 14.95),
    ('jr01', 'Joe Rut - Genuine Wood Grained Finish', 14.95);
