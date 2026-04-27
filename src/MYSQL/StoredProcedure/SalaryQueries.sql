-- =====================================================================
-- SCHEMA (No Join)
-- employee (emp_id, emp_name, salary, dept)
-- =====================================================================

--// Third Highest Salary of Employee
SELECT DISTINCT salary
FROM employee
ORDER BY salary DESC
LIMIT 2,1;

--// Third Highest Salary per Department
SELECT dept, salary
FROM (
    SELECT dept, salary,
           DENSE_RANK() OVER (PARTITION BY dept ORDER BY salary DESC) AS rnk
    FROM employee
) AS ranked
WHERE rnk = 3;

--// Third Highest Salary per Department with Employee Name
SELECT dept, emp_name, salary
FROM (
    SELECT dept, emp_name, salary,
           DENSE_RANK() OVER (PARTITION BY dept ORDER BY salary DESC) AS rnk
    FROM employee
) AS ranked
WHERE rnk = 3;

-- =====================================================================
-- SCHEMA (With Join / Normalized)
-- department (dept_id, dept_name)
-- employee   (emp_id, emp_name, salary, dept_id)
-- =====================================================================

--// Third Highest Salary per Department with Employee Name
SELECT d.dept_name, ranked.emp_name, ranked.salary
FROM (
    SELECT e.dept_id, e.emp_name, e.salary,
           DENSE_RANK() OVER (PARTITION BY e.dept_id ORDER BY e.salary DESC) AS rnk
    FROM employee e
) AS ranked
JOIN department d ON d.dept_id = ranked.dept_id
WHERE ranked.rnk = 3;

-- =====================================================================
-- NOTES / TIPS
-- 1. No Join → 'dept' column exists directly in employee table
-- 2. With Join → employee has 'dept_id', join with department to get dept_name
-- 3. DENSE_RANK() → use for department-wise ranking
-- 4. LIMIT → use for global ranking (not department-wise)
-- =====================================================================
