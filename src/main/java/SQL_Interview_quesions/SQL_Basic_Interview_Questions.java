package SQL_Interview_quesions;

public class SQL_Basic_Interview_Questions {

    /*

    SQL Interview Questions and Answers for Automation QA Testers (10+ Years Experience)
    For an Automation QA Engineer, Senior SDET, QA Lead or Automation Test Architect with 10+ years of
    experience, SQL interview preparation should focus on practical database testing, complex queries,
    backend validation, API database testing and automation using Java.
    Since you're working with Selenium, Java, TestNG, Cucumber BDD, Oracle Database and DBeaver, I'll
    focus on SQL questions relevant to your automation testing experience.

    1. SQL Interview Topics for 10+ Years Experience
    Category	                Topics	                                        Priority
    SQL Fundamentals	        DDL, DML, DCL, TCL	                            High
    SQL Constraints	            Primary Key, Foreign Key, Unique, NOT NULL	    High
    SQL Joins	                INNER, LEFT, RIGHT, FULL, SELF	                Very High
    SQL Functions	            COUNT, SUM, AVG, MAX, MIN	                    High
    SQL Queries	                Subqueries, correlated subqueries	            Very High
    Advanced SQL	            CTE, RANK, DENSE_RANK, ROW_NUMBER	            Very High
    Database Testing	        Data integrity, CRUD validation	                Very High
    API Database Testing	    Request and response validation	                Very High
    Java Database Automation	JDBC, ResultSet, PreparedStatement	            Very High
    Database Transactions	    COMMIT, ROLLBACK, ACID	                        High
    Performance Testing	        Indexes, execution plans	                    High
    Scenario-Based Questions	Real-time automation scenarios	                Very High

    2. SQL Basic Interview Questions with Answers
    Q1. What is SQL?
    SQL (Structured Query Language) is used to create, retrieve, update and delete data in relational
    databases.
    In automation testing, SQL is useful for:
    Validating application data against database records.
    Verifying API transactions.
    Checking data integrity.
    Preparing test data.
    Validating backend business logic.
    Cleaning up test data after execution.

    Q2. What are DDL, DML, DCL and TCL commands?
    Category	Commands	                            Purpose
    DDL	        CREATE, ALTER, DROP, TRUNCATE	        Database structure
    DML	        INSERT, UPDATE, DELETE	                Data manipulation
    DQL	        SELECT	                                Data retrieval
    DCL	        GRANT, REVOKE	                        Access control
    TCL	        COMMIT, ROLLBACK, SAVEPOINT	            Transaction control

    Example: CREATE TABLE Employees (emp_id NUMBER PRIMARY KEY, emp_name VARCHAR2(100), salary NUMBER,
    department VARCHAR2(50));

    Insert data:
    INSERT INTO Employees VALUES (101, 'John', 50000, 'IT');
    INSERT INTO Employees VALUES (102, 'David', 60000, 'HR');
    INSERT INTO Employees VALUES (103, 'Smith', 70000, 'IT');
    COMMIT;

    Retrieve data: SELECT * FROM Employees;
    Update data: UPDATE Employees SET salary = 80000 WHERE emp_id = 101;

    Delete data: DELETE FROM Employees WHERE emp_id = 103;

    Q3. What is the difference between DELETE, TRUNCATE and DROP?
    DELETE	                                TRUNCATE	                DROP
    Removes selected or all rows	        Removes all rows	        Removes the table
    Supports WHERE	                        No WHERE	                No WHERE
    DML	                                    DDL	                        DDL
    Can roll back before commit	            Cannot roll back in Oracle	Cannot roll back in Oracle
    Table structure remains	                Table structure remains	    Table structure removed

    Interview scenario:
    You need to remove test records created by automation.
    Which command would you use?
    Answer: DELETE with a WHERE condition, ideally using a unique test-run identifier.
    DELETE FROM Employees WHERE emp_id = 101;

    3. SQL Joins Interview Questions
    Q4. What are different types of joins?
    SQL joins combine records from related tables.
    Consider two tables.
    Employees
    emp_id	        emp_name	        dept_id
    101	            John	            10
    102	            David	            20
    103	            Smith	            30
    104	            Alex	            NULL

    Departments
    dept_id	        dept_name
    10	            IT
    20	            HR
    40	            Finance

    INNER JOIN
    Returns matching records from both tables.
    SELECT e.emp_id, e.emp_name, d.dept_name FROM Employees e INNER JOIN Departments d
    ON e.dept_id = d.dept_id;

    Output:
    emp_id	            emp_name	        dept_name
    101	                John	            IT
    102	                David	            HR

    LEFT JOIN
    Returns all employees, including those without matching departments.
    SELECT e.emp_name, d.dept_name FROM Employees e LEFT JOIN Departments d ON e.dept_id = d.dept_id;

    RIGHT JOIN
    Returns all departments, including departments without employees.
    SELECT e.emp_name, d.dept_name FROM Employees e RIGHT JOIN Departments d ON e.dept_id = d.dept_id;

    FULL OUTER JOIN
    Returns matched and unmatched records from both tables.
    SELECT e.emp_name, d.dept_name FROM Employees e FULL OUTER JOIN Departments d ON e.dept_id = d.dept_id;

    Q5. How do you find employees without departments?
    SELECT e.emp_id, e.emp_name FROM Employees e LEFT JOIN Departments d ON e.dept_id = d.dept_id
    WHERE d.dept_id IS NULL;

    Expected output:
    emp_id	        emp_name
    103	            Smith
    104	            Alex

    Automation testing scenario:
    You need to identify employees with invalid or missing department references.
    This query helps identify potential data-integrity problems.

    4. Advanced SQL Interview Questions
    Q6. How do you find the second-highest salary?
    Method 1: Using MAX
    SELECT MAX(salary) FROM Employees WHERE salary < (SELECT MAX(salary) FROM Employees);

    Method 2: Using DENSE_RANK
    SELECT salary FROM (SELECT salary,DENSE_RANK() OVER (ORDER BY salary DESC) AS salary_rank FROM Employees)
    WHERE salary_rank = 2;
    DENSE_RANK() handles duplicate salaries without gaps in ranking.

    Q7. What is the difference between RANK, DENSE_RANK and ROW_NUMBER?
    Consider salaries:
    Salary
    90000
    80000
    80000
    70000

    SELECT salary, RANK() OVER (ORDER BY salary DESC) AS rank_no, DENSE_RANK() OVER (ORDER BY salary DESC)
     AS dense_rank_no, ROW_NUMBER() OVER (ORDER BY salary DESC) AS row_no FROM Employees;

     Conceptual output:
    Salary	    RANK	DENSE_RANK	ROW_NUMBER
    90000	    1	    1	        1
    80000	    2	    2	        2
    80000	    2	    2	        3
    70000	    4	    3	        4
    Important: ROW_NUMBER() assigns different numbers to tied rows. Add a unique tie-breaker to ORDER BY for
    deterministic results.

    Q8. How do you find duplicate records?
    SELECT emp_name, COUNT(*) FROM Employees GROUP BY emp_name HAVING COUNT(*) > 1;

    Real-time QA scenario:
    After registering a customer through an API, you discover duplicate customer records.
    You can verify duplicates using:
    SELECT email, COUNT(*) FROM Customers GROUP BY email HAVING COUNT(*) > 1;

    Q9. How do you retrieve the highest salary from each department?
    SELECT emp_id, emp_name, department, salary FROM (SELECT e.*, DENSE_RANK() OVER (PARTITION BY department
    ORDER BY salary DESC) AS salary_rank FROM Employees e) WHERE salary_rank = 1;

    This includes employees tied for the highest salary.

    Q10. What is the difference between WHERE and HAVING?
    WHERE: Filters individual records before grouping.
    HAVING: Filters groups after aggregation.
    SELECT department, COUNT(*) FROM Employees WHERE salary > 30000 GROUP BY department HAVING COUNT(*) > 2;

    5. Database Testing Interview Questions for Senior Automation QA
    These are particularly important for your experience level.

    Q11. How do you validate database records after submitting a UI form?
    Scenario:
    A customer registers through a web application.
    Answer:
    Enter customer information using Selenium.
    Submit the registration form.
    Capture the generated customer ID.
    Connect to the database using JDBC.
    Execute a SELECT query.
    Compare database values with submitted information.
    Assert that the record was created correctly.

    Example:
    SELECT customer_id, customer_name, email FROM Customers WHERE customer_id = 1001;

    Q12. How do you validate an API response against the database?
    Scenario:
    API endpoint: GET /api/customers/1001
    Response:
    {
    "customerId": 1001,
    "customerName": "John",
    "status": "ACTIVE"
    }

    Database query: SELECT customer_name, status FROM Customers WHERE customer_id = 1001;

    Validation:
    API customer name equals database customer name.
    API status equals database status.
    Customer ID matches.
    No unexpected duplicate records exist.

    Q13. How do you validate database records using Selenium Java and JDBC?
    import java.sql.*;
    public class DatabaseValidation {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:oracle:thin:@//localhost:1521/FREEPDB1";
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");
        String query = "SELECT emp_name FROM Employees WHERE emp_id = ?";
        try (Connection con = DriverManager.getConnection( url, username, password);
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, 101);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String actualName = rs.getString("emp_name");
                    String expectedName = "John";
                    if (!expectedName.equals(actualName)) { throw new AssertionError(
                            "Database validation failed");
                    }

                    System.out.println("Database validation passed");
                } else {
                    throw new AssertionError("Employee record not found");
                }
            }
            }
        }
    }

    Interview explanation:
    "I use JDBC with PreparedStatement to retrieve database records and compare them against UI or API
    results. I integrate these validations into my TestNG or Cucumber automation framework."


    6. SQL Scenario-Based Interview Questions for 10+ Years Experience
    Prepare detailed answers for these questions.
    No.	Interview Question	Expected Focus
    14	How do you validate database records after UI transactions?	Selenium + JDBC
    15	How do you validate API response data against Oracle DB?	REST API + SQL
    16	How do you test stored procedures?	Input/output validation
    17	How do you validate foreign key constraints?	Data integrity
    18	How do you test database transactions?	COMMIT and ROLLBACK
    19	How do you validate millions of records?	Batch validation and reconciliation
    20	How do you identify slow SQL queries?	Execution plans and indexes
    21	How do you handle database connections in parallel automation?	Connection isolation and pooling
    22	How do you validate data migration?	Source/target comparison
    23	How do you test duplicate records?	GROUP BY and HAVING
    24	How do you validate NULL values?	IS NULL / IS NOT NULL
    25	How do you test database triggers?	Before/after validation
    26	How do you handle test data cleanup?	Transaction rollback or targeted DELETE
    27	How do you validate pagination at database level?	ORDER BY and row limits
    28	How do you test concurrent database updates?	Isolation and consistency
    29	How do you validate ETL transformations?	Source-to-target rules
    30	How do you integrate database testing into Jenkins?	CI/CD automation

    7. SQL Coding Questions for Senior SDET Interviews
    Practise writing these queries without referring to notes.
    Find the second-highest salary.
    Find the third-highest salary.
    Find duplicate employee records.
    Delete duplicate records while retaining one record.
    Find employees earning more than their manager.
    Find employees without departments.
    Find departments without employees.
    Find the highest-paid employee in each department.
    Find employees whose salary exceeds the department average.
    Find the top three salaries in each department.
    Find customers who have never placed an order.
    Find customers who placed more than five orders.
    Find the latest order for each customer.
    Find duplicate email addresses.
    Find records created in the last seven days.
    Find missing IDs in a sequence.
    Find the total sales for each month.
    Find the difference between INNER JOIN and EXISTS.
    Find the number of employees in each department.
    Compare two tables and identify mismatched records.

    8. Advanced Interview Questions for QA Leads and Automation Architects
    At 10+ years of experience, I recommend preparing architecture-level answers too.
    Q31. How would you design a reusable database validation framework using Java, Selenium, Cucumber and JDBC?

    Cover:
    Database configuration management
    JDBC connection management
    Reusable SQL utilities
    PreparedStatement
    Test data management
    Parallel execution
    Secure credential handling
    Reporting and logging

    Q32. How would you validate data consistency across multiple microservices?
    Cover:
    API and database validation
    Eventual consistency
    Asynchronous processing
    Correlation IDs
    Retry mechanisms with timeouts
    Data reconciliation

    Q33. How would you automate database testing in Jenkins?
    Cover:
    Environment-specific configuration
    Database credentials stored securely
    Maven execution
    Cucumber scenarios
    Database assertions
    Test reporting
    Cleanup after execution

    Q34. How would you optimise a slow SQL query used in automation?
    Cover:
    Execution plan analysis
    Index usage
    Filtering unnecessary records
    Avoiding unnecessary joins
    Query parameterisation
    Measuring performance before and after changes

    Q35. How would you handle database validation during parallel TestNG execution?
    Cover:
    Separate database connections per concurrent operation
    Thread-safe test data
    Unique test identifiers
    Transaction isolation
    Reliable resource cleanup

    9. Important SQL Concepts to Revise
    For advanced interviews, understand:
    CTE: Organises complex SQL using WITH.
    Window functions: Calculate rankings and aggregates while preserving individual rows.
    Indexes: Understand when they help and when they introduce overhead.
    ACID: Atomicity, Consistency, Isolation and Durability.
    EXPLAIN PLAN: Understand how Oracle executes a query.
    Transactions: Understand rollback, commit and concurrent updates.
    Data reconciliation: Compare source and target records for completeness and accuracy.

    My Recommendation
    For your 10+ years of Automation QA experience, prioritise preparation in this order:
    SQL joins and complex queries
    Second-highest salary, duplicates and ranking functions
    Real-time database testing scenarios
    Java JDBC integration with TestNG and Cucumber
    API response versus database validation
    Database transactions and data integrity
    SQL performance and query optimisation
    Automation framework architecture and Jenkins integration

    Most important: In senior-level interviews, don't just explain SQL syntax. Be prepared to explain how
    you used SQL to identify defects, validate business transactions, automate database checks and improve
    test reliability.

    A useful next step would be a 50-question SQL interview preparation set with detailed answers, Oracle
    SQL queries, expected outputs and real-time Automation QA scenarios, progressing from intermediate to
    architect-level questions.


    */
}
