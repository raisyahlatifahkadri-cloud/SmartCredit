![SmartCredit banner] <img width="1280" height="400" alt="smartcredit_banner" src="https://github.com/user-attachments/assets/04fff727-61e7-40ac-85d2-a08f008c094f" />


# SmartCredit – Credit Simulation and Financing Eligibility

A Java Swing desktop application built for the SmartCredit case study project (Group 6).

## Features
- Login backed by a users table (demo password stored as SHA-256).
- Summary dashboard with a dynamic bar chart from the database.
- Basic applicant data management (add, view, delete) and a list of credit types.
- Flat and effective interest simulation, 6–60 month tenor comparison, installment-to-income ratio, and Smart Advisor.
- Save simulation results as loan applications.
- Record installment payments using commit/rollback transactions, with duplicate installment number prevention.
- Application list using JOIN, applicant import from Excel, and report export to Excel.
- OOP model: abstract class `Kredit`, interface `LoanCalculator`, subclasses `KreditKendaraan`, `KreditUsaha`, and `KreditMultiguna`, overriding, polymorphism, and encapsulation.

## Tech Stack
| Part | Technology |
|---|---|
| Language | Java 17 |
| UI | Java Swing |
| Database | MySQL 8+ (MySQL Connector/J 9.1.0) |
| Excel | Apache POI 5.3.0 |
| Charts | JFreeChart 1.5.5 |
| Build | Maven |
| IDE | Apache NetBeans |

## Screenshots
<img width="1641" height="1010" alt="image" src="https://github.com/user-attachments/assets/942ff656-53fa-46fe-81db-74a0703ae8d4" />


## Project Structure
```
src/main/java/com/smartcredit/   config, dao, model, service, ui, util
database/                        SQL schema and sample data
docs/                            Banner and screenshots
pom.xml                          Maven dependencies
```

## Requirements
- JDK 17 or newer
- Apache NetBeans (Maven project)
- MySQL 8+
- Maven

## Getting Started
1. Start MySQL.
2. Import `database/smartcredit.sql` using phpMyAdmin or MySQL Workbench.
3. Optional: run `database/seed_pemohon.sql` to add 10 sample applicants and 15 sample applications.
4. If your MySQL configuration differs, set these environment variables:
   - `SMARTCREDIT_DB_URL` (default `jdbc:mysql://localhost:3306/smartcredit?useSSL=false&serverTimezone=Asia/Jakarta&allowPublicKeyRetrieval=true`)
   - `SMARTCREDIT_DB_USER` (default `root`)
   - `SMARTCREDIT_DB_PASS` (default empty)
5. Open the `smartcredit` folder in NetBeans as a Maven project.
6. Wait for Maven to download the libraries, then run `com.smartcredit.App` or `mvn clean compile exec:java`.
7. Demo login: **admin** / **admin123**

## Formulas
- **Flat:** total interest = principal × annual rate × (tenor/12); installment = (principal + total interest) / tenor.
- **Effective (annuity):** installment = P × i / (1 − (1+i)^−n), where i = annual rate / 12 / 100.
- **Installment ratio:** monthly installment / monthly income × 100%.
- The 30% limit is only a simulation threshold for this assignment, not a real credit decision.

## Development Notes
This is an academic prototype using dummy data, not a real lending system. Validate and test it before any demonstration. Database operations use `PreparedStatement`. For real-world use, replace the demo authentication with proper account management and adaptive password hashing (such as BCrypt), and add role-based authorization, audit logs, and a privacy policy.
