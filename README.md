# Table-Creator

**Table-Creator** is a Java project that allows users to **create MySQL tables through the command line**. The project uses **Maven** as its build tool.  

---

## Overview

- **TableCreator**: Main class responsible for creating tables based on user input.  
- **TestConnection**: Utility class used to verify that the project can successfully connect to the database.  

> ⚠️ Before running the project, make sure to update the database credentials (username, password, and database name) in the code to match your MySQL server setup.

---

## How to Run

1. Run the **main method** in the `TableCreator` class.  
2. You will be prompted to provide the following:  
   1. **Table name**  
   2. **Number of columns**  

3. For each column, enter:  
   - **Column name**  
   - **Column type** (e.g., `INT`, `VARCHAR(255)`, `DATE`, etc.)

4. After table creation, verify it in **MySQL Workbench** by running:
DESCRIBE table_name;



This project was developed using **IntelliJ IDEA Community Edition**.  

To run and test the project, it is recommended to have:  
- **MySQL Server** installed for creating and managing your databases.  
- **MySQL Workbench** for graphical visualization of databases and tables.  

An example of a table successfully created via command-line input is shown in the file: `table_creation_example.png`.  

With this project, users can easily create various **MySQL tables directly from the command line**.  