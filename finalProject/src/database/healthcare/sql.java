package database.healthcare;

public class sql {
    CREATE DATABASE healthcare;
    USE healthcare;

    CREATE TABLE users (
            id INT AUTO_INCREMENT PRIMARY KEY,
            name VARCHAR(50),
    email VARCHAR(50) UNIQUE,
    password VARCHAR(50),
    role VARCHAR(20)
);

    CREATE TABLE appointments (
            id INT AUTO_INCREMENT PRIMARY KEY,
            patient_email VARCHAR(50),
    doctor VARCHAR(50),
    date VARCHAR(20),
    status VARCHAR(20)
);

}
