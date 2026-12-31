CREATE DATABASE IF NOT EXISTS student_service_db;
CREATE DATABASE IF NOT EXISTS course_service_db;
CREATE DATABASE IF NOT EXISTS marks_service_db;

USE student_service_db;
CREATE TABLE IF NOT EXISTS departments (
    department_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    department_name VARCHAR(120) NOT NULL UNIQUE
);
CREATE TABLE IF NOT EXISTS students (
    student_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(160) NOT NULL,
    email VARCHAR(254) NOT NULL UNIQUE,
    department_id BIGINT NOT NULL,
    CONSTRAINT fk_student_department FOREIGN KEY (department_id) REFERENCES departments (department_id)
);

USE course_service_db;
CREATE TABLE IF NOT EXISTS courses (
    course_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(160) NOT NULL,
    department_name VARCHAR(120) NOT NULL
);

USE marks_service_db;
CREATE TABLE IF NOT EXISTS marks (
    mark_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    score DECIMAL(5,2) NOT NULL,
    CONSTRAINT chk_marks_range CHECK (score >= 0 AND score <= 100),
    CONSTRAINT uq_student_course UNIQUE (student_id, course_id)
);
