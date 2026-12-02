SELECT DISTINCT course FROM students;

SELECT COUNT(*) AS total_students
FROM students;

SELECT course, COUNT(*) AS student_count
FROM students
GROUP BY course;

SELECT AVG(age) as average_age
FROM students;
