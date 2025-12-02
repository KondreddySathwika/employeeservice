

# Employee Management Database – SQL Project

This project demonstrates a simple **Employee Management System** built using SQL.
It showcases operations such as table creation, data insertion, updating, deletion, and retrieval using `SELECT` queries.
The database stores employee details such as personal information, department, designation, salary, and contact info.

## 📌 Project Overview

The system contains an `employee` table with the following fields:

* **EMP_ID** – Unique identifier for each employee
* **EMP_NAME** – Employee full name
* **DEPARTMENT** – Department such as IT, CSE, etc.
* **DESIGNATION** – Job role (Programmer, Tester, etc.)
* **SALARY** – Monthly salary of the employee
* **EMAIL** – Official email address
* **JOINING_D** – Date of joining
* **CONTACT_NO** – Contact number

The project demonstrates how to:

* Create and manage tables
* Insert new employee records
* Update existing employee details
* Delete specific rows based on conditions
* Display all employee records using `SELECT * FROM employee;`

## 📸 Snapshot of Output

The output shown in the SQL Command Line displays the employee records after various SQL operations such as **insert**, **update**, and **delete**.
For example:

* Employee salary was updated for a specific employee.
* One record was deleted, leaving only one employee in the final query output.

These outputs help verify that the CRUD operations were executed successfully.

## 🧰 Technologies Used

* **Oracle SQL / SQL Plus Command Line**
* **Relational Database Concepts**
* **DML & DDL Commands**

## 📝 Key SQL Queries Used

```sql
SELECT * FROM employee;

INSERT INTO employee VALUES (...);

UPDATE employee 
SET SALARY = 70000 
WHERE EMP_ID = 101;

DELETE FROM employee
WHERE EMP_ID = 101;
```

## 🎯 Purpose of This Project

This mini-project is useful for:

* Understanding basic SQL operations
* Learning how CRUD works in relational databases
* Practicing SQL for interviews or academic projects
* Demonstrating SQL proficiency on GitHub

## 🚀 Future Enhancements

* Add constraints like PRIMARY KEY, UNIQUE, CHECK, NOT NULL
* Create additional tables (Departments, Projects, etc.)
* Implement joins to fetch combined data
* Build a frontend UI to interact with the SQL database



Output :
   ![WhatsApp Image 2025-12-02 at 18 59 34_b64832a7](https://github.com/user-attachments/assets/00a55638-5cfc-45d9-af95-a0a4245afb9c)
   
  ![WhatsApp Image 2025-12-02 at 19 01 03_b35cb9d5](https://github.com/user-attachments/assets/38f6b567-686d-4139-9cde-21c0d9f991d9)
  ![WhatsApp Image 2025-12-02 at 19 01 45_abc3141c](https://github.com/user-attachments/assets/4cf9a137-6a10-45d4-bcb7-62792b9dc6eb)




