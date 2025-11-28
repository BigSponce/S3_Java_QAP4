-- Hospital Management System Database Setup
-- Run this script in pgAdmin to create the database and table

-- Step 1: Create the database (run this in the default 'postgres' database)
CREATE DATABASE hospital_db;

-- Step 2: Connect to hospital_db, then run the following:

-- Create the patients table
CREATE TABLE patients (
    patient_id INTEGER PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    date_of_birth DATE NOT NULL
);

-- Insert some sample data (optional)
INSERT INTO patients (patient_id, first_name, last_name, date_of_birth) VALUES
(1, 'John', 'Smith', '1985-03-15'),
(2, 'Sarah', 'Johnson', '1990-07-22'),
(3, 'Michael', 'Williams', '1978-11-30');

-- Verify the data
SELECT * FROM patients;

-- Note: Make sure to update the database credentials in PatientDatabaseHandler.java:
-- - DB_URL: jdbc:postgresql://localhost:5432/hospital_db
-- - DB_USER: your PostgreSQL username (default: postgres)
-- - DB_PASSWORD: your PostgreSQL password
