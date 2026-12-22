# MTE Scoring System

A Spring Boot web application for recording midterm exam scores. Each record includes the student's name, registration number, subject, score and exam date. The score list marks results of 75 or higher as **Passed** and lower scores as **Failed**.

## What you can do

- Register a local account and sign in.
- Add a score by selecting a subject and entering a mark from 0 to 100.
- Search the score list by student, registration number, subject or result.
- Edit a score or delete a record.

## About this version

This repository contains the version submitted for the midterm project. The [portfolio screenshots](https://bongalosjeru.github.io/) show a different version with a dashboard, pagination, CSV export and password reset. Those features are absent from this source.

**Local demo only.** Registration grants every new account the admin role, so all registered users can manage all scores. Use fictional data and a test password. The application listens on the local computer only. The database script creates empty tables without student records, user accounts or password hashes.

## Run on Windows

Use JDK 17 and MySQL. The repository includes the Maven Wrapper.

1. Create an empty database named `mte_db` and import [database/mte_db.sql](database/mte_db.sql) into it using phpMyAdmin or MySQL Workbench.
2. Open PowerShell in the folder containing `pom.xml`. Set your local database credentials for the current terminal and start the app.

```powershell
$env:MTE_DB_USER = Read-Host "MySQL username"
$env:MTE_DB_PASSWORD = [System.Net.NetworkCredential]::new("", (Read-Host "MySQL password" -AsSecureString)).Password
.\mvnw.cmd spring-boot:run
```

3. Open [the registration page](http://127.0.0.1:9090/register), create a demo account and [sign in](http://127.0.0.1:9090/login).
4. Choose **Add Score**. Try a score of 74, then edit it to 75 to see the result change.

The default database URL is `jdbc:mysql://localhost:3306/mte_db?serverTimezone=UTC`. Set `MTE_DB_URL` to use another local port or database. On macOS or Linux, set the same environment variables and run `./mvnw spring-boot:run`.

## Project structure

| Path | Contents |
| --- | --- |
| [Java source](src/main/java/com/example/mtescores) | Spring MVC controllers, Spring Security configuration, JPA entity, repository and service |
| [Templates](src/main/resources/templates) | Thymeleaf pages for login, registration, the score list and the score form |
| [Database](database/mte_db.sql) | MySQL schema for users, authorities and exam scores |

[Jeru Bongalos’s portfolio](https://bongalosjeru.github.io/)
