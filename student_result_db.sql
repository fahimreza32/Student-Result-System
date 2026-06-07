-- ============================================================
--  Student Result System — Database Setup
--  Course : SE-409 — Advanced Enterprise Java
--  Student: Fahim Reza | ID: 1032
-- ============================================================

-- Step 1: Create database
CREATE DATABASE IF NOT EXISTS student_result_db;
USE student_result_db;

-- Step 2: Create table
CREATE TABLE IF NOT EXISTS student_results (
    sl          INT AUTO_INCREMENT PRIMARY KEY,
    student_id  INT          NOT NULL UNIQUE,
    student_name VARCHAR(100) NOT NULL,
    mark1       INT          NOT NULL CHECK (mark1 BETWEEN 0 AND 100),
    mark2       INT          NOT NULL CHECK (mark2 BETWEEN 0 AND 100),
    mark3       INT          NOT NULL CHECK (mark3 BETWEEN 0 AND 100),
    total       INT          NOT NULL,
    grade       VARCHAR(3)   NOT NULL,
    created_at  TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);

-- Step 3: Grade reference table
CREATE TABLE IF NOT EXISTS grade_scale (
    grade       VARCHAR(3)  PRIMARY KEY,
    min_avg     INT         NOT NULL,
    max_avg     INT         NOT NULL,
    description VARCHAR(30) NOT NULL
);

INSERT INTO grade_scale VALUES
    ('A+', 90, 100, 'Outstanding'),
    ('A',  80,  89, 'Excellent'),
    ('B',  70,  79, 'Very Good'),
    ('C',  60,  69, 'Good'),
    ('D',  50,  59, 'Pass'),
    ('F',   0,  49, 'Fail');

-- Step 4: Useful VIEW — shows result with grade description
CREATE OR REPLACE VIEW student_result_view AS
    SELECT
        r.student_id,
        r.student_name,
        r.mark1, r.mark2, r.mark3,
        r.total,
        ROUND(r.total / 3.0, 2)  AS average,
        r.grade,
        g.description,
        r.created_at
    FROM student_results r
    JOIN grade_scale g ON r.grade = g.grade
    ORDER BY r.total DESC;

-- Step 5: Sample data (Fahim Reza - ID: 1032)
INSERT INTO student_results (student_id, student_name, mark1, mark2, mark3, total, grade)
VALUES
    (1032, 'Fahim Reza',   88, 92, 79, 259, 'A'),
    (1033, 'Rahim Uddin',  75, 68, 82, 225, 'B'),
    (1034, 'Nusrat Jahan', 95, 91, 87, 273, 'A+');

-- Step 6: Useful queries
SELECT * FROM student_results;
SELECT * FROM student_result_view;

-- Find students who passed
SELECT student_name, total, grade
FROM student_results
WHERE grade != 'F'
ORDER BY total DESC;

-- Count per grade
SELECT grade, COUNT(*) AS total_students
FROM student_results
GROUP BY grade
ORDER BY grade;

-- Step 7: Stored Procedure — insert a student
DELIMITER $$
CREATE PROCEDURE AddStudent(
    IN p_id    INT,
    IN p_name  VARCHAR(100),
    IN p_m1    INT,
    IN p_m2    INT,
    IN p_m3    INT,
    IN p_total INT,
    IN p_grade VARCHAR(3)
)
BEGIN
    INSERT INTO student_results (student_id, student_name, mark1, mark2, mark3, total, grade)
    VALUES (p_id, p_name, p_m1, p_m2, p_m3, p_total, p_grade);
END$$
DELIMITER ;

-- Example call:
-- CALL AddStudent(1035, 'Test Student', 80, 85, 90, 255, 'A');
