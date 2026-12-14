# ReTech Service Center — POS & Repair Suite

A full-stack desktop management application built with **JavaFX**, **FXML**, **Hibernate / JPA**, and **MySQL** for managing repair service center operations—from customer registration and device intake to spare parts stock, repair history, invoicing, and analytics reporting.

---

## Key Features

* **Dashboard & Live KPIs**
  * Real-time summary cards for Total Customers, Active Repairs, Ready for Collection, Low Stock Alerts, and Collected Revenue.
  * Repair status breakdown counts (`Received`, `Diagnosing`, `In Progress`, `Completed` / `Ready`, `Delivered`, `Cancelled`).
  * Quick-view tables for **Low Stock Spare Parts** and **Recent Repairs**.
* **Customer & User Management**
  * Role-based user registration (`Admin`, `Technician`, `Receptionist`) with validation and clear/reset workflows.
  * Customer directory lookup integrated directly into device intake dropdowns.
* **Device Intake & Repair Tracking**
  * Register incoming devices with repair ID, customer selection, device type, brand, model, serial number, dates, assigned technician, estimated charge, and technician notes.
  * Row selection support to load existing repair records back into the form and keep table data synchronized across tab navigation.
* **Spare Parts & Allocation**
  * Track spare parts inventory (`partCode`, `part_name`, `category`, `compatible_model`, `quantity`, `reorder_level`, `supplier`, `unit_price`) and monitor low-stock thresholds.
* **Invoices & Payments**
  * Track repair billing, net totals, collected payments, pending balances, payment methods, and payment statuses.
* **Repair History**
  * Historical view of completed, delivered, and ongoing repairs with status and date filtering.
* **Reports & Analytics**
  * Generate breakdowns across **Saved Snapshots**, **Revenue & Payment Summary**, **Repair History Summary**, and **Spare Parts Usage**.
  * Filter by report type, date range (`From Date` – `To Date`), and status.
  * Save report snapshots to the database and export current report rows to **CSV** (`retech-report.csv`).

---

## Tech Stack

| Layer | Technologies |
| :--- | :--- |
| **UI & Presentation** | JavaFX, FXML, SceneBuilder-compatible layouts, `TableView`, `ComboBox`, `DatePicker` |
| **Business Logic** | Java (OOP, DTOs, Service & ServiceImpl layer, `AlertUtil`, `SceneManager`) |
| **Persistence** | Hibernate ORM / JPA (`SessionFactory`, HQL queries), MySQL |
| **Build & Environment** | Java (JDK 17 / 21), Maven / IntelliJ IDEA, Windows / PowerShell |

---

## Project Architecture

```text
src/
├── controller/          # JavaFX FXML controllers (Dashboard, Device Intake, Reports, SignUp, etc.)
├── DTO/                 # Data Transfer Objects (RepairDTO, ReportBreakdownDTO, userDTO, etc.)
├── entity/              # JPA/Hibernate entities (CustomerEntity, InvoiceEntity, RepairHistoryEntity, ReportSnapshotEntity, etc.)
├── repository/          # Data access & HQL query logic (ReportRepository, etc.)
├── service/             # Service interfaces & implementations
├── util/                # Utilities (HibernateUtil, AlertUtil, SceneManager)
└── resources/
    └── view/            # FXML views (dashboard.fxml, deviceIntakeView.fxml, reportAndAnalyticsView.fxml, etc.)
```

---

## Database Setup (MySQL)

1. Create and select your database in MySQL:

   ```sql
   CREATE DATABASE IF NOT EXISTS retech_service_db;
   USE retech_service_db;
   ```

2. Verify your Hibernate configuration (`hibernate.cfg.xml` / `HibernateUtil`) points to the right JDBC URL, username, password, and annotated entity classes.

3. Optional sample seed data for testing:

   * **`invoice_payment` sample rows:**

     ```sql
     INSERT INTO invoice_payment (
         invoice_id, repair_id, customer_device, parts_total, service_fee,
         discount, net_total, paid_amount, balance_amount, payment_method,
         payment_status, notes
     ) VALUES
     ('INV-0001', 'REP-0001', 'Kasun Perera - HP Pavilion 15', 14500.00, 4500.00, 500.00, 18500.00, 18500.00, 0.00, 'Cash', 'Paid', 'Screen replacement completed and paid in full.'),
     ('INV-0002', 'REP-0002', 'Nimali Fernando - Dell Latitude 5420', 19000.00, 6000.00, 1000.00, 24000.00, 15000.00, 9000.00, 'Card (Visa / Master)', 'Partially Paid', 'Battery and keyboard serviced; balance due on pickup.'),
     ('INV-0003', 'REP-0003', 'Tharindu Silva - MacBook Air M1', 26500.00, 7500.00, 1500.00, 32500.00, 0.00, 32500.00, 'Bank Transfer', 'Pending', 'Logic board diagnostic and power IC repair.'),
     ('INV-0004', 'REP-0004', 'Dilani Jayawardena - Lenovo IdeaPad 3', 8500.00, 4000.00, 500.00, 12000.00, 12000.00, 0.00, 'Cash', 'Paid', 'SSD upgrade and OS clean install.'),
     ('INV-0005', 'REP-0005', 'Chamara Wickramasinghe - Asus VivoBook', 12000.00, 4500.00, 500.00, 16000.00, 10000.00, 6000.00, 'QR / LankaPay', 'Partially Paid', 'Charging port replaced; remaining balance pending.');
     ```

   * **`repair` sample rows:**

     ```sql
     INSERT INTO repair (
         repairId, ServiceCharge, assignedTechnician, brand, customerId,
         deviceType, estimatedCompletionDate, model, receivedDate,
         serialNumber, technicianNotes
     ) VALUES
     ('REP-0001', 4500.00, 'Lahiru Silva', 'HP', 'CUST-0001', 'Laptop', '2026-12-03', 'Pavilion 15', '2026-12-01', 'SN-HP-1001', 'Replaced cracked LCD panel and verified display output.'),
     ('REP-0002', 6000.00, 'Kavindu Rajapaksha', 'Dell', 'CUST-0002', 'Laptop', '2026-12-06', 'Latitude 5420', '2026-12-03', 'SN-DL-1002', 'Battery installed; running charging cycle and keyboard test.'),
     ('REP-0003', 7500.00, 'Lahiru Silva', 'Apple', 'CUST-0003', 'Laptop', '2026-12-10', 'MacBook Air M1', '2026-12-06', 'SN-AP-1003', 'Awaiting spare IC approval for logic board repair.'),
     ('REP-0004', 4000.00, 'Sahan Madushanka', 'Lenovo', 'CUST-0004', 'Laptop', '2026-12-11', 'IdeaPad 3', '2026-12-09', 'SN-LN-1004', 'Upgraded storage, cloned OS, and handed over to customer.'),
     ('REP-0005', 4500.00, 'Kavindu Rajapaksha', 'Asus', 'CUST-0005', 'Laptop', '2026-12-15', 'VivoBook', '2026-12-12', 'SN-AS-1005', 'Replaced loose charging port; steady 19V input confirmed.');
     ```

   * **`repair_history` sample rows:**

     ```sql
     INSERT INTO repair_history (
         repair_id, customer_name, device_model, technician, status,
         completed_date, parts_used, total_cost, payment_summary, service_notes
     ) VALUES
     ('REP-0001', 'Kasun Perera', 'HP Pavilion 15', 'Lahiru Silva', 'Completed', '2026-12-03', '15.6 FHD IPS Display', 18500.00, 'Paid (INV-0001 - Cash)', 'Replaced cracked LCD panel and verified display output.'),
     ('REP-0002', 'Nimali Fernando', 'Dell Latitude 5420', 'Kavindu Rajapaksha', 'Delivered', '2026-12-06', 'OEM 4-Cell Battery, Backlit Keyboard', 24000.00, 'Partially Paid (INV-0002 - Card)', 'Battery installed; keyboard tested and device handed over.'),
     ('REP-0003', 'Tharindu Silva', 'MacBook Air M1', 'Lahiru Silva', 'In Progress', '2026-12-10', 'USB-C Power Controller IC', 32500.00, 'Pending (INV-0003 - Bank Transfer)', 'Power IC replaced; running stability diagnostics.'),
     ('REP-0004', 'Dilani Jayawardena', 'Lenovo IdeaPad 3', 'Sahan Madushanka', 'Delivered', '2026-12-11', '512GB NVMe SSD', 12000.00, 'Paid (INV-0004 - Cash)', 'Upgraded storage, cloned OS, and handed over to customer.'),
     ('REP-0005', 'Chamara Wickramasinghe', 'Asus VivoBook', 'Kavindu Rajapaksha', 'Completed', '2026-12-14', 'DC Charging Jack Assembly', 16000.00, 'Partially Paid (INV-0005 - QR / LankaPay)', 'Replaced loose charging port; steady 19V input confirmed.');
     ```

   * **`spare_parts` sample rows:**

     ```sql
     INSERT INTO spare_parts (
         category, partCode, compatible_model, part_name,
         quantity, reorder_level, supplier, unit_price
     ) VALUES
     ('Display', 'PRT-0001', 'HP Pavilion 15', '15.6 FHD IPS Display Panel', 12, 4, 'Lanka Tech Wholesale', 14500.00),
     ('Battery', 'PRT-0002', 'Dell Latitude 5420', 'OEM 4-Cell Li-Ion Battery', 8, 3, 'Apex Parts Distribution', 9500.00),
     ('Motherboard IC', 'PRT-0003', 'MacBook Air M1', 'USB-C Power Controller IC', 3, 5, 'Silicon Components LK', 6800.00),
     ('Storage', 'PRT-0004', 'Lenovo IdeaPad 3', '512GB NVMe M.2 PCIe SSD', 20, 5, 'Metro IT Supply', 11500.00),
     ('Charging Port', 'PRT-0005', 'Asus VivoBook', 'DC Charging Jack Assembly', 2, 4, 'Lanka Tech Wholesale', 3200.00);
     ```

---

## Running the Application

1. Open the project in your IDE (such as IntelliJ IDEA) and ensure MySQL Server is running.
2. Confirm JavaFX SDK / module arguments (if not bundled automatically) are configured on your run configuration.
3. Run your main application entry point and navigate across modules via the sidebar.

---

## Notes for Development

* HQL queries reference **entity field names** (e.g., `c.customerId`, `c.fullName`) rather than raw database column names (`customer_id`, `fullname`).
* Persistent `ObservableList` collections paired with `Platform.runLater(...)` keep table rows and dashboard/report states smooth when switching between views.
