<div align="center">

# ReTech Service Center — POS & Repair Suite

**Desktop Point-of-Sale, Device Intake, Spare Parts Inventory, Invoicing & Analytics Application**

![Java](https://img.shields.io/badge/Java-17%2F21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-FXML-2B5B84?style=for-the-badge)
![Hibernate](https://img.shields.io/badge/Hibernate-JPA-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)

</div>

---

## Overview

**ReTech Service Center — POS & Repair Suite** is a JavaFX and Hibernate/JPA desktop application built for managing electronics repair center workflows—from customer onboarding and device intake to spare parts allocation, billing, repair history, and analytics reporting.

* **Layered Architecture:** Organized across Controllers, DTOs, Entities, Services, Repositories, and Utilities.
* **Reliable UI State:** Uses persistent `ObservableList` collections with `Platform.runLater(...)` so tables and filters remain responsive across view transitions.
* **Operational Visibility:** Provides live dashboard KPIs, low-stock reorder alerts, invoice balance calculations, snapshot saving, and CSV report exports.

---

## Demo Login & Creating a New Account

### Demo Credentials (Fictional Seed Data)

Use the fictional test account below after loading the SQL seed script:

| Field | Value |
| :--- | :--- |
| **Username** | `admin` |
| **Password** | `1234` |
| **Role** | `Admin` |

### Creating a New Account via the App

1. Open the application to the **Login** screen (`LoginView.fxml`).
2. Click **Sign Up** to open the registration screen.
3. Fill in **Full Name**, **Username**, **Email**, **Password**, and select a **Role** (`Admin`, `Technician`, or `Receptionist`).
4. Submit the form to create a new account in the `users` table, then return to the **Login** screen to sign in.

---

## Setup Instructions

### 1. Prerequisites

* **Java JDK** (17 or 21) and **JavaFX SDK** configured in your IDE (e.g., IntelliJ IDEA)
* **MySQL Server** running locally or on a reachable host
* **Maven** (if managed via `pom.xml`)

### 2. Database Setup

1. Create the `retech_service_center_db` database and execute the project's SQL schema and fictional seed script in MySQL Workbench or the MySQL CLI:

   ```sql
   CREATE DATABASE IF NOT EXISTS retech_service_center_db
       CHARACTER SET utf8mb4
       COLLATE utf8mb4_unicode_ci;
   USE retech_service_center_db;
   ```

2. Run the full schema and seed SQL script so all tables (`users`, `customer`, `repair`, `manage_repair`, `spare_parts`, `part_allocation`, `invoice_payment`, `repair_history`, `report_snapshots`) and sample records are populated.

### 3. Configure Database Connection

Update your Hibernate configuration (`hibernate.cfg.xml` or `HibernateUtil`) with the local MySQL credentials:

```xml
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/retech_service_center_db?createDatabaseIfNotExist=true&amp;useSSL=false&amp;serverTimezone=UTC</property>
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">YOUR_MYSQL_PASSWORD</property>
```

### 4. Run the Application

1. Open the project in your IDE and verify **JavaFX VM options** (e.g., `--module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml`) if required by your setup.
2. Run the main application class.
3. Log in with `admin` / `1234` (or register a new test account) and explore the modules.

---

## Project Structure

```text
├── controller/          # JavaFX UI controllers
├── DTO/                 # Data Transfer Objects
├── entity/              # JPA / Hibernate entity classes
├── repository/          # Database / HQL queries
├── service/             # Business logic interfaces & implementations
├── util/                # HibernateUtil, SceneManager, AlertUtil
└── resources/view/      # FXML layout files
```

---

## Disclaimer

All sample users, customers, devices, parts, invoices, and test records in this repository and its SQL seed data are **fictional test data** created strictly for development, demonstration, and evaluation purposes.
