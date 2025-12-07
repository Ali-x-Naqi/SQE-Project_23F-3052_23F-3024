# SQE Semester Project - Test Automation Framework

**Students:**
- Ali Naqi (23F-3052)
- Wijdan Hyder (23F-3024)

## Project Overview
This project contains a Test Automation Framework developed for the Software Quality Engineering semester project. It features data-driven testing using Excel, Database (MySQL), and Redis, along with Allure reporting.

## Deliverables Checklist
- [x] Fully functional Test Automation Framework
- [x] Data-Driven Tests (Excel, Database, Redis)
- [x] Example Scripts (Login, Search, Checkout/Cart, Registration)
- [x] Integration with Allure Reporting
- [ ] Recorded Video (To be recorded by user)

## Prerequisites
1. **Java JDK 17+**
2. **Maven**
3. **Google Chrome** & ChromeDriver (managed automatically by Selenium Manager)
4. **XAMPP (MySQL)** - Port 3306
   - Run this SQL in phpMyAdmin:
     ```sql
     CREATE DATABASE IF NOT EXISTS automation_project;
     USE automation_project;
     CREATE TABLE IF NOT EXISTS users (
         id INT AUTO_INCREMENT PRIMARY KEY,
         username VARCHAR(50) NOT NULL,
         password VARCHAR(50) NOT NULL
     );
     INSERT INTO users (username, password) VALUES ('ali.naqi@sqe.com', 'password123');
     ```
5. **Memurai (Redis for Windows)** - Port 6379

## How to Run Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Features
```bash
# Run Login Test (Database Driven)
mvn test -Dcucumber.filter.tags="@DBLogin"

# Run Registration Test (Excel Driven)
mvn test -Dcucumber.filter.tags="@TestCase1"

# Run Shop/Cart Test
mvn test -Dcucumber.filter.tags="@TestCase15"
```

## Generating Reports
After running tests, generate the Allure report:
```bash
mvn allure:serve
```

## Video Recording Instructions
1. Open your screen recording software (e.g., OBS, Bandicam).
2. Start the recording.
3. Open a terminal in this directory.
4. Run `mvn test` to execute the full suite.
5. Wait for execution to finish and the build to succeed.
6. Run `mvn allure:serve` to show the generated report.
7. Stop recording.
