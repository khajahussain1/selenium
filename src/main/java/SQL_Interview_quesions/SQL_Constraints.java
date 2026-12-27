package SQL_Interview_quesions;

public class SQL_Constraints {

    /*
    1. What are constraints in SQL?
    Constraints restrict the type of data that can be inserted, updated or deleted in a database.
    Oracle supports constraints such as PRIMARY KEY, FOREIGN KEY, UNIQUE, NOT NULL and CHECK.

    Types of SQL constraints
    Constraint	    Purpose	                                           Example
    PRIMARY KEY	    Uniquely identifies each record	                   employee_id
    FOREIGN KEY	    Establishes a relationship between tables	       department_id
    UNIQUE	        Prevents duplicate values	                       email
    NOT NULL	    Prevents NULL values	                           employee_name
    CHECK	        Validates a condition	                           salary > 0
    DEFAULT	        Supplies a default value when omitted	           status = 'ACTIVE'

    Important: DEFAULT is a column feature, not a separate integrity constraint in Oracle.

    2. PRIMARY KEY Constraint
    A Primary Key uniquely identifies each record in a table.

    Rules
    Cannot contain duplicate values.
    Cannot contain NULL values.
    A table can have only one Primary Key constraint.
    A Primary Key can consist of one or multiple columns.

    Example
    CREATE TABLE Employees (employee_id NUMBER PRIMARY KEY,employee_name VARCHAR2(100),salary NUMBER);

    Insert records:
    INSERT INTO Employees VALUES (101, 'Khaja', 50000);
    INSERT INTO Employees VALUES (102, 'Rahul', 60000);
    INSERT INTO Employees VALUES (103, 'John', 70000);

    COMMIT;

    Fetch records:
    SELECT * FROM Employees;

    Output:
    employee_id	         employee_name	     salary
    101	                 Khaja	             50000
    102	                 Rahul	             60000
    103	                 John	             70000


    What happens if we insert a duplicate Primary Key?
    INSERT INTO Employees VALUES (101, 'David', 80000);

    Error: ORA-00001: unique constraint violated

    Reason: Employee ID 101 already exists.
    The Primary Key prevents duplicate records with the same key.


    3. FOREIGN KEY Constraint
    A Foreign Key creates a relationship between two tables.

    For example:
    Department table contains department information.
    Employee table contains employee information.
    Each employee belongs to a department.

    The Foreign Key ensures that the referenced department exists.
    Let's understand with a complete example.

    Step 1: Create Department Table (Parent Table)
    CREATE TABLE Departments (department_id NUMBER PRIMARY KEY,department_name VARCHAR2(100) NOT NULL,
    location VARCHAR2(100));

    Here:
    department_id is the Primary Key.
    department_name cannot be NULL.
    location stores the department's location.

    Step 2: Insert Department Records
    INSERT INTO Departments VALUES (10, 'IT', 'Hyderabad');
    INSERT INTO Departments VALUES (20, 'HR', 'Bangalore');
    INSERT INTO Departments VALUES (30, 'Finance', 'Chennai');
    INSERT INTO Departments VALUES (40, 'Testing', 'Pune');

    COMMIT;

    Execute: SELECT * FROM Departments;

    Output:
    department_id	   department_name	      location
    10	               IT	                  Hyderabad
    20	               HR	                  Bangalore
    30	               Finance	              Chennai
    40	               Testing	              Pune

    Step 3: Create Employee Table (Child Table)
    CREATE TABLE Employee_Details (employee_id NUMBER PRIMARY KEY, employee_name VARCHAR2(100) NOT NULL,
    email VARCHAR2(100) UNIQUE, salary NUMBER CHECK (salary > 0), department_id NUMBER,CONSTRAINT fk_department
    FOREIGN KEY (department_id) REFERENCES Departments(department_id));

    Explanation
    Primary Key: employee_id NUMBER PRIMARY KEY
    Each employee must have a unique ID.

    NOT NULL: employee_name VARCHAR2(100) NOT NULL
    Employee name is mandatory.

    UNIQUE: email VARCHAR2(100) UNIQUE
    Two employees cannot have the same non-NULL email address.

    CHECK: salary NUMBER CHECK (salary > 0)
    Salary must be greater than zero when a non-NULL salary is provided.

    Foreign Key:
    CONSTRAINT fk_department
    FOREIGN KEY (department_id)
    REFERENCES Departments(department_id)

    This establishes the relationship:
    Departments.department_id is the Primary Key.
    Employee_Details.department_id is the Foreign Key.

    Note: Because department_id is not declared NOT NULL, an employee may also have a NULL department ID.

    4. Insert Data into Employee Table
    INSERT INTO Employee_Details VALUES (101, 'Khaja', 'khaja@gmail.com', 50000, 10);
    INSERT INTO Employee_Details VALUES (102, 'Rahul', 'rahul@gmail.com', 60000, 20);
    INSERT INTO Employee_Details VALUES (103, 'John', 'john@gmail.com', 70000, 10);
    INSERT INTO Employee_Details VALUES (104, 'David', 'david@gmail.com', 45000, 30);
    INSERT INTO Employee_Details VALUES (105, 'Priya', 'priya@gmail.com', 55000, 20);

    COMMIT;

    Fetch data: SELECT * FROM Employee_Details;

    Output:
    employee_id	        employee_name	salary	department_id
    101	                Khaja	        50000	10
    102	                Rahul	        60000	20
    103	                John	        70000	10
    104	                David	        45000	30
    105	                Priya	        55000	20

    Notice:
    Khaja belongs to IT.
    Rahul belongs to HR.
    John belongs to IT.
    David belongs to Finance.
    Priya belongs to HR.
    The department names are stored in the Departments table, not in Employee_Details.

    Types of SQL Joins
    There are six commonly used types of joins:
    Join Type	        Description
    INNER JOIN	        Returns matching records from both tables
    LEFT JOIN	        Returns all records from the left table and matching records from the right
    RIGHT JOIN	        Returns all records from the right table and matching records from the left
    FULL OUTER JOIN	    Returns all records from both tables
    CROSS JOIN	        Returns every possible combination of rows
    SELF JOIN	        Joins a table with itself



    5. Fetch Data from Two Tables Using JOIN
    This is one of the most important concepts in SQL.

    Question: How do we fetch employee names along with their department names?
    We use SQL JOIN.

    Example 1: INNER JOIN
    SELECT e.employee_id, e.employee_name, e.salary, d.department_name, d.location FROM Employee_Details e
    INNER JOIN Departments d ON e.department_id = d.department_id;

    Output:
    employee_id	    employee_name	        salary	    department_name	        location
    101	            Khaja	                50000	    IT	                    Hyderabad
    102	            Rahul	                60000	    HR	                    Bangalore
    103	            John	                70000	    IT	                    Hyderabad
    104	            David	                45000	    Finance	                Chennai
    105	            Priya	                55000	    HR	                    Bangalore


    How does INNER JOIN work?
    Consider this condition: ON e.department_id = d.department_id
    SQL matches department IDs from both tables.

    For example:

    Employee table:
    employee_id = 101
    employee_name = Khaja
    department_id = 10

    Department table:
    department_id = 10
    department_name = IT
    location = Hyderabad

    Because both department IDs are 10, SQL combines the matching information.
    Result: 101 | Khaja | IT | Hyderabad

    6. LEFT JOIN (LEFT OUTER JOIN)
    LEFT JOIN returns:
    All records from the left table.
    Matching records from the right table.
    NULL for right-table columns without a match.
    Example
    SELECT d.department_id, d.department_name, e.employee_name FROM Departments d LEFT JOIN Employee_Details e
    ON d.department_id = e.department_id;

    Output:
    department_id	department_name	    employee_name
    10	            IT	                Khaja
    10	            IT	                John
    20	            HR	                Rahul
    20	            HR	                Priya
    30	            Finance	            David
    40	            Testing	            NULL

    Explanation
    Department 40 (Testing) has no employees.
    However, LEFT JOIN still displays the department because Departments is the left table.
    This is useful when you want to identify departments without employees.

    Fetch Departments Without Employees
    SELECT d.department_id, d.department_name FROM Departments d LEFT JOIN Employee_Details e
    ON d.department_id = e.department_id WHERE e.employee_id IS NULL;

    Output:
    department_id	department_name
    40	            Testing

    7. RIGHT JOIN (RIGHT OUTER JOIN)
    RIGHT JOIN returns all records from the right table and matching records from the left table.

    SELECT e.employee_name, d.department_name FROM Employee_Details e RIGHT JOIN Departments d
    ON e.department_id = d.department_id;

    Output:
    employee_name	department_name
    Khaja	        IT
    John	        IT
    Rahul	        HR
    Priya	        HR
    David	        Finance
    NULL	        Testing

    The Testing department appears even though it has no employees.

    8. FULL OUTER JOIN
    FULL OUTER JOIN returns:
    All matching records.
    Unmatched records from the left table.
    Unmatched records from the right table.

    SELECT e.employee_id, e.employee_name, d.department_name FROM Employee_Details e
    FULL OUTER JOIN Departments d ON e.department_id = d.department_id;

    In our example, it returns the five employees and the Testing department without an employee.

    CROSS JOIN
    Purpose: Generate all possible combinations between two tables.
    SELECT E.EMP_NAME, D.DEPT_NAME FROM EMPLOYEES E CROSS JOIN DEPARTMENTS D;

    Output (partial):
    EMP_NAME	DEPT_NAME
    Rahul	    IT
    Rahul	    HR
    Rahul	    Finance
    Priya	    IT
    Priya	    HR
    Priya	    Finance

    There are:
    5 employees
    3 departments

    Therefore:
    5 × 3 = 15 records
    When to use: When generating combinations of test data.
    For example, testing combinations of browsers and operating systems.

    SELF JOIN
    Purpose: Join a table with itself.
    Suppose the EMPLOYEES table contains:

    EMP_ID	    EMP_NAME	MANAGER_ID
    101	        Rahul	    NULL
    102	        Priya	    101
    103	        Ahmed	    101
    104	        John	    102

    To identify employees and their managers:
    SELECT E.EMP_NAME AS EMPLOYEE, M.EMP_NAME AS MANAGER FROM EMPLOYEES E LEFT JOIN EMPLOYEES M
    ON E.MANAGER_ID = M.EMP_ID;

    Output:
    EMPLOYEE	MANAGER
    Rahul	    NULL
    Priya	    Rahul
    Ahmed	    Rahul
    John	    Priya

    Explanation:
    Here, the EMPLOYEES table is referenced twice:
    E represents employees.
    M represents managers.
    When to use: Employee-manager relationships, hierarchical data and parent-child relationships.

    Execute JOIN queries
    -- INNER JOIN
    SELECT * FROM EMPLOYEES E INNER JOIN DEPARTMENTS D ON E.DEPT_ID = D.DEPT_ID;

    -- LEFT JOIN
    SELECT * FROM EMPLOYEES E LEFT JOIN DEPARTMENTS D ON E.DEPT_ID = D.DEPT_ID;

    -- RIGHT JOIN
    SELECT * FROM EMPLOYEES E RIGHT JOIN DEPARTMENTS D ON E.DEPT_ID = D.DEPT_ID;

    -- FULL OUTER JOIN
    SELECT * FROM EMPLOYEES E FULL OUTER JOIN DEPARTMENTS D ON E.DEPT_ID = D.DEPT_ID;


    9. What Happens When a Foreign Key Is Violated?
    Suppose we execute:
    INSERT INTO Employee_Details VALUES (106, 'Ahmed', 'ahmed@gmail.com', 65000, 99);

    This attempts to assign employee 106 to department 99.
    But department 99 does not exist in the Departments table.
    Oracle rejects the operation.

    Error: ORA-02291: integrity constraint violated - parent key not found

    Why?
    Because of this constraint: FOREIGN KEY (department_id) REFERENCES Departments(department_id)
    It prevents referencing a department that does not exist.

    Correct approach
    First create the department:
    INSERT INTO Departments VALUES (99, 'Automation', 'Hyderabad');
    Then insert the employee:
    INSERT INTO Employee_Details VALUES (106,'Ahmed','ahmed@gmail.com',65000,99);

    COMMIT;

    Now both statements succeed.

    10. How to Fetch Specific Data from Two Tables
    Let's practise some important SQL queries.

    Query 1: Fetch Employees Working in IT
    SELECT e.employee_name, d.department_name FROM Employee_Details e INNER JOIN Departments d
    ON e.department_id = d.department_id WHERE d.department_name = 'IT';

    Output:
    employee_name	department_name
    Khaja	        IT
    John	        IT

    Query 2: Fetch Employees with Salary Greater Than 50000
    SELECT e.employee_name, e.salary, d.department_name FROM Employee_Details e INNER JOIN Departments d
    ON e.department_id = d.department_id WHERE e.salary > 50000;

    Query 3: Count Employees in Each Department
    SELECT d.department_name, COUNT(e.employee_id) AS total_employees FROM Departments d
    LEFT JOIN Employee_Details e ON d.department_id = e.department_id GROUP BY d.department_name;

    Output before inserting department 99:
    department_name	    total_employees
    IT	                2
    HR	                2
    Finance	            1
    Testing	            0

    After inserting Ahmed into department 99, the results also include:
    department_name	        total_employees
    Automation	            1

    Query 4: Fetch the Highest Salary in Each Department
    SELECT d.department_name, MAX(e.salary) AS highest_salary FROM Departments d INNER JOIN Employee_Details e
    ON d.department_id = e.department_id GROUP BY d.department_name;

    Query 5: Fetch Employees from Hyderabad
    SELECT e.employee_name, e.salary, d.location FROM Employee_Details e INNER JOIN Departments d
    ON e.department_id = d.department_id WHERE d.location = 'Hyderabad';

    11. Difference Between Primary Key and Foreign Key
    Primary Key	                                Foreign Key
    Uniquely identifies a row	                References a key in another or the same table
    Does not allow NULL	                        Can allow NULL
    Does not allow duplicates	                Allows duplicates
    Only one Primary Key constraint per table	Multiple Foreign Key constraints are allowed
    Used to identify records	                Used to maintain relationships

    Real-time example
    Consider an e-commerce application.
    Customers table:
    CREATE TABLE Customers (customer_id NUMBER PRIMARY KEY, customer_name VARCHAR2(100));

    Orders table:
    CREATE TABLE Orders (order_id NUMBER PRIMARY KEY,order_amount NUMBER,customer_id NUMBER,
    CONSTRAINT fk_customer
    FOREIGN KEY (customer_id)
    REFERENCES Customers(customer_id));

    Here:
    One customer can place multiple orders.
    Every non-NULL customer_id in Orders must reference an existing customer.
    Multiple orders can have the same customer_id.

    Fetch Customer Orders
    SELECT c.customer_id, c.customer_name, o.order_id, o.order_amount FROM Customers c INNER JOIN Orders o
    ON c.customer_id = o.customer_id;
    This is an example of a one-to-many relationship.

    12. How to Check Constraints in Oracle SQL
    You can inspect the constraints defined on a table using Oracle's data dictionary.
    SELECT constraint_name, constraint_type, table_name, status FROM user_constraints
    WHERE table_name = 'EMPLOYEE_DETAILS';

    Constraint Types:
    Code	        Meaning
    P	            Primary Key
    R	            Foreign Key
    U	            Unique
    C	            Check or NOT NULL

    To see which columns are involved:
    SELECT c.constraint_name, c.constraint_type, cc.column_name FROM user_constraints c
    JOIN user_cons_columns cc ON c.constraint_name = cc.constraint_name AND c.table_name = cc.table_name
    WHERE c.table_name = 'EMPLOYEE_DETAILS';

    13. Important SQL Interview Questions
    Here are some questions commonly used to test understanding of constraints and joins.

    Q1. Can a Primary Key contain NULL?
    No.

    Q2. Can a Foreign Key contain NULL?
    Yes, unless a NOT NULL constraint is applied.

    Q3. Can a Foreign Key contain duplicate values?
    Yes.

    Q4. Can a table have multiple Primary Keys?
    A table can have only one Primary Key constraint, but that constraint can include multiple columns.

    Q5. Can we join two tables without Primary Key and Foreign Key constraints?
    Yes. JOIN works using the condition specified in the query. Constraints are not required to perform a JOIN.

    Q6. What happens if we delete a parent record referenced by a child record?
    By default, Oracle prevents the deletion and raises an integrity constraint error. Other behaviours can be configured using options such as ON DELETE CASCADE.

    Q7. What is the difference between INNER JOIN and LEFT JOIN?
    INNER JOIN returns matching records.
    LEFT JOIN returns all left-table records, including those without a match.


    14. Summary
    SQL Concept	Purpose
    CREATE TABLE	Creates a database table
    PRIMARY KEY	Uniquely identifies records
    FOREIGN KEY	Maintains relationships between tables
    UNIQUE	Prevents duplicate values
    NOT NULL	Makes a column mandatory
    CHECK	Validates values against a condition
    INNER JOIN	Fetches matching records
    LEFT JOIN	Fetches all left-table records
    RIGHT JOIN	Fetches all right-table records
    FULL OUTER JOIN	Fetches matched and unmatched records
    GROUP BY	Groups records for aggregation

    Important SQL JOIN Interview Questions
    Here are some common interview questions for SQL and automation testing.

    Q1. What is the difference between INNER JOIN and LEFT JOIN?
    INNER JOIN returns only matching records.
    LEFT JOIN returns all records from the left table, including unmatched records.

    Q2. What is the difference between LEFT JOIN and RIGHT JOIN?
    LEFT JOIN preserves all records from the left table.
    RIGHT JOIN preserves all records from the right table.

    Q3. Can we join three tables?
    Yes.
    Example:
    SELECT E.EMP_NAME, D.DEPT_NAME, L.LOCATION_NAME FROM EMPLOYEES E INNER JOIN DEPARTMENTS D
    ON E.DEPT_ID = D.DEPT_ID INNER JOIN LOCATIONS L ON D.LOCATION_ID = L.LOCATION_ID;
    This example assumes DEPARTMENTS contains LOCATION_ID and a LOCATIONS table exists.

    Q4. Which join is commonly used in database testing?
    INNER JOIN and LEFT JOIN are particularly useful for checking related data and identifying missing
    relationships.

    Q5. What happens if the joining columns contain NULL?
    A normal equality condition such as E.DEPT_ID = D.DEPT_ID does not match NULL values, even when both
    columns contain NULL.

    Quick Summary
    JOIN	            Matching records	    Unmatched left records	Unmatched right records
    INNER JOIN	        Yes	                    No	                    No
    LEFT JOIN	        Yes	                    Yes	                    No
    RIGHT JOIN	        Yes	                    No	                    Yes
    FULL OUTER JOIN	    Yes	                    Yes	                    Yes
    CROSS JOIN	        All                     combinations	        Not applicable	Not applicable
    SELF JOIN	        Depends on join type	Depends on join type	Depends on join type

    My recommendation for your Oracle SQL learning
    Since you are using Oracle Database with DBeaver and Java Selenium automation, practise these topics
    in this order:
    INNER JOIN: Validate matching employee and department records.
    LEFT JOIN: Find employees with missing department records.
    RIGHT JOIN: Find departments without employees.
    FULL OUTER JOIN: Compare records across two tables.
    SELF JOIN: Validate employee-manager relationships.
    CROSS JOIN: Generate test-data combinations.
    CREATE TABLE and INSERT
    PRIMARY KEY and FOREIGN KEY
    SELECT with WHERE
    INNER JOIN and LEFT JOIN
    GROUP BY and HAVING
    Subqueries
    Java JDBC database validation

    The most important concept to remember: A Foreign Key maintains the relationship between tables, while
    a JOIN retrieves related data from those tables.

    */
}
