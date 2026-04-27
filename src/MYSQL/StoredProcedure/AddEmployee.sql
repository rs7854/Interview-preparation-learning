DELIMITER

CREATE PROCEDURE addEmployee(
                            IN emp_name VARCHAR(100)
                            IN emp_salary DECIMAL(10,2)
                            IN emp_dept VARCHAR(50)
                            )

BEGIN
    INSERT into employees (name,salary,dept)
    VALUES(emp_name,emp_salary,emp_dept);
END

DELIMITER ;


CALL AddEmployee('Alice', 'HR', 55000.00);