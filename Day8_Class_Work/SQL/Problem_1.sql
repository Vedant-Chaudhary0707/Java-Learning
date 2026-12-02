CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(20) NOT NULL,
    fees INT 
);

INSERT INTO courses
(course_id, course_name, fees)
VALUES
(1, 'JAVA', 9000),
(2, 'PYTHON', 10000),
(3, 'C', 5000),
(4, 'CPP', 35000),
(5, 'RUST', 40000);

SELECT * FROM courses;

SELECT course_name, fees FROM courses
WHERE fees > 10000
ORDER BY fees DESC;

UPDATE courses
SET fees = 10000 
WHERE course_name = 'C';

DELETE FROM courses
WHERE course_id = 2;

SELECT * FROM courses;

SELECT COUNT(*) AS total_courses
FROM courses;

SELECT AVG(fees) AS average_fees
FROM courses;

SELECT MIN(fees) AS minimum_fees
FROM courses;

SELECT MAX(fees) AS maximum_fees
FROM courses;

SELECT course, COUNT(*) AS student_count
FROM students
GROUP BY course;