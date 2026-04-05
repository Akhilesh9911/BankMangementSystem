# Bank Management System

A Java Swing desktop application simulating basic ATM/bank operations.

## Features
- Account creation (3-step registration form)
- Login with Card Number and PIN
- Deposit money
- Cash Withdrawal (with balance check)
- Fast Cash (preset withdrawal amounts)
- Balance Enquiry
- Mini Statement (last 10 transactions in a table)
- PIN Change

## Tech Stack
- Java SE (Swing)
- MySQL 8.x
- JDBC (mysql-connector-java-8.0.28)
- JCalendar (for date picker in signup)

## Setup Instructions

### 1. Database Setup
Run the schema file in MySQL:
```
mysql -u root -p < schema.sql
```

Or paste the contents of `schema.sql` into MySQL Workbench and execute.

### 2. Update DB Credentials
Open `src/BankManagementSystem/Conn.java` and update:
```java
connection = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/bankmangementsystem?useSSL=false&serverTimezone=UTC",
    "root",       // your username
    "yourpassword" // your password
);
```

### 3. Compile
Add both JARs to your classpath:
- `mysql-connector-java-8.0.28.jar`
- `jcalendar-tz-1.3.3-4.jar`

In IntelliJ IDEA: File → Project Structure → Libraries → Add both JARs.

### 4. Run
Run `Login.java` as the main entry point.

## Database Tables
| Table        | Purpose                              |
|--------------|--------------------------------------|
| signup       | Personal details (Page 1)            |
| signuptwo    | Additional details (Page 2)          |
| signupthree  | Account type, card number, PIN       |
| login        | Card number + PIN for authentication |
| bank         | All transactions (deposits/withdrawals) |
