# Student Record Management System

A basic JavaFX + JDBC + PostgreSQL CRUD application for managing student records.

## Features

- Add new student records
- Display all records in a JavaFX TableView
- Update selected student records
- Delete selected student records
- Clear input fields
- PostgreSQL database connection using JDBC
- JavaFX GUI with FXML

## Requirements

- Java JDK 17 or newer
- Maven
- PostgreSQL
- VS Code, IntelliJ IDEA, Eclipse, or NetBeans

## Database Setup

Open PostgreSQL or pgAdmin and run:

```sql
CREATE DATABASE studentdb;
```

Then run the script inside:

```text
database/schema.sql
```

## PostgreSQL Credentials

Edit this file before running:

```text
src/main/java/com/example/studentrecords/DBConnection.java
```

Replace:

```java
"postgres",
"your_password"
```

with your PostgreSQL username and password.

## Run the Project

From the project folder, run:

```bash
mvn clean javafx:run
```

## Project Structure

```text
student_record_management_system/
├── database/
│   └── schema.sql
├── src/main/java/com/example/studentrecords/
│   ├── MainApp.java
│   ├── Controller.java
│   ├── DBConnection.java
│   ├── Student.java
│   └── YearLevel.java
├── src/main/resources/com/example/studentrecords/
│   └── main.fxml
├── pom.xml
└── README.md
```
