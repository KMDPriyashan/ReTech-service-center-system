-- ============================================================================
-- ReTech Service Center — Clean & Complete MySQL Database Script
-- ============================================================================

CREATE DATABASE IF NOT EXISTS retech_service_center_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE retech_service_center_db;

SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS part_allocation;
DROP TABLE IF EXISTS invoice_payment;
DROP TABLE IF EXISTS repair_history;
DROP TABLE IF EXISTS manage_repair;
DROP TABLE IF EXISTS repair;
DROP TABLE IF EXISTS report_snapshots;
DROP TABLE IF EXISTS spare_parts;
DROP TABLE IF EXISTS customer;
DROP TABLE IF EXISTS users;

SET FOREIGN_KEY_CHECKS = 1;

-- ----------------------------------------------------------------------------
-- 1. Users Table
-- ----------------------------------------------------------------------------
CREATE TABLE users (
    user_id    INT AUTO_INCREMENT PRIMARY KEY,
    username   VARCHAR(50)  NOT NULL UNIQUE,
    password   VARCHAR(255) NOT NULL,
    full_name  VARCHAR(100) NOT NULL,
    role       VARCHAR(20)  NOT NULL DEFAULT 'TECHNICIAN',
    is_active  BOOLEAN      NOT NULL DEFAULT TRUE
);

-- ----------------------------------------------------------------------------
-- 2. Customer Table
-- ----------------------------------------------------------------------------
CREATE TABLE customer (
    customer_id  VARCHAR(50)  NOT NULL PRIMARY KEY,
    fullname     VARCHAR(255) NOT NULL,
    email        VARCHAR(100),
    phone_number VARCHAR(20),
    address      VARCHAR(255)
);

-- ----------------------------------------------------------------------------
-- 3. Repair Table (Device Intake)
-- ----------------------------------------------------------------------------
CREATE TABLE repair (
    repairId                VARCHAR(50) NOT NULL PRIMARY KEY,
    ServiceCharge           DOUBLE      NOT NULL DEFAULT 0.0,
    assignedTechnician      VARCHAR(100),
    brand                   VARCHAR(100),
    customerId              VARCHAR(50) NOT NULL,
    deviceType              VARCHAR(100),
    estimatedCompletionDate DATE,
    model                   VARCHAR(100),
    receivedDate            DATE,
    serialNumber            VARCHAR(100),
    technicianNotes         TEXT,
    CONSTRAINT fk_repair_customer
        FOREIGN KEY (customerId) REFERENCES customer (customer_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- ----------------------------------------------------------------------------
-- 4. Manage Repair Table
-- ----------------------------------------------------------------------------
CREATE TABLE manage_repair (
    repairId           VARCHAR(50)  NOT NULL PRIMARY KEY,
    customerName       VARCHAR(255),
    device             VARCHAR(255),
    repairStatus       VARCHAR(50),
    assignedTechnician VARCHAR(100),
    serviceCharge      DOUBLE       NOT NULL DEFAULT 0.0,
    technicianNotes    TEXT
);

-- ----------------------------------------------------------------------------
-- 5. Spare Parts Inventory Table
-- ----------------------------------------------------------------------------
CREATE TABLE spare_parts (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    category         VARCHAR(100),
    partCode         VARCHAR(50)  NOT NULL UNIQUE,
    compatible_model VARCHAR(255),
    part_name        VARCHAR(255) NOT NULL,
    quantity         INT          NOT NULL DEFAULT 0,
    reorder_level    INT          NOT NULL DEFAULT 0,
    supplier         VARCHAR(255),
    unit_price       DOUBLE       NOT NULL DEFAULT 0.0
);

-- ----------------------------------------------------------------------------
-- 6. Part Allocation Table
-- ----------------------------------------------------------------------------
CREATE TABLE part_allocation (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    allocateNote      TEXT,
    allocatedQty      VARCHAR(50),
    allocationId      VARCHAR(50) NOT NULL UNIQUE,
    deviceAndCustomer VARCHAR(255),
    lineTotal         DOUBLE      NOT NULL DEFAULT 0.0,
    partName          VARCHAR(255),
    repairId          VARCHAR(50),
    stock             INT         NOT NULL DEFAULT 0,
    unitPrice         DOUBLE      NOT NULL DEFAULT 0.0,
    CONSTRAINT fk_part_allocation_repair
        FOREIGN KEY (repairId) REFERENCES repair (repairId)
        ON UPDATE CASCADE
        ON DELETE SET NULL
);

-- ----------------------------------------------------------------------------
-- 7. Invoice & Payment Table
-- ----------------------------------------------------------------------------
CREATE TABLE invoice_payment (
    invoice_id      VARCHAR(50) NOT NULL PRIMARY KEY,
    repair_id       VARCHAR(50) NOT NULL,
    customer_device VARCHAR(255),
    parts_total     DOUBLE      NOT NULL DEFAULT 0.0,
    service_fee     DOUBLE      NOT NULL DEFAULT 0.0,
    discount        DOUBLE      NOT NULL DEFAULT 0.0,
    net_total       DOUBLE      NOT NULL DEFAULT 0.0,
    paid_amount     DOUBLE      NOT NULL DEFAULT 0.0,
    balance_amount  DOUBLE      NOT NULL DEFAULT 0.0,
    payment_method  VARCHAR(50),
    payment_status  VARCHAR(50),
    notes           TEXT,
    CONSTRAINT fk_invoice_repair
        FOREIGN KEY (repair_id) REFERENCES repair (repairId)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- ----------------------------------------------------------------------------
-- 8. Repair History Table
-- ----------------------------------------------------------------------------
CREATE TABLE repair_history (
    repair_id       VARCHAR(50) NOT NULL PRIMARY KEY,
    customer_name   VARCHAR(255),
    device_model    VARCHAR(255),
    technician      VARCHAR(100),
    status          VARCHAR(50),
    completed_date  DATE,
    parts_used      TEXT,
    total_cost      DOUBLE      NOT NULL DEFAULT 0.0,
    payment_summary VARCHAR(255),
    service_notes   TEXT
);

-- ----------------------------------------------------------------------------
-- 9. Report Snapshots Table
-- ----------------------------------------------------------------------------
CREATE TABLE report_snapshots (
    id                   INT AUTO_INCREMENT PRIMARY KEY,
    report_id            VARCHAR(50)  NOT NULL UNIQUE,
    report_type          VARCHAR(100) NOT NULL,
    reference_id         VARCHAR(50),
    record_date          DATE,
    category_or_customer VARCHAR(255),
    description          TEXT,
    status               VARCHAR(50),
    amount               DOUBLE       NOT NULL DEFAULT 0.0,
    collected_amount     DOUBLE       NOT NULL DEFAULT 0.0,
    pending_amount       DOUBLE       NOT NULL DEFAULT 0.0
);

-- ============================================================================
-- Seed Data
-- ============================================================================

INSERT INTO users (is_active, full_name, password, role, username) VALUES
(TRUE,  'Admin User',       'password123', 'Admin',      'admin'),
(TRUE,  'Staff User',       'retech2026',  'Staff',      'staff'),
(TRUE,  'Kamal Perera',     'pass123',     'Admin',      'kamal123'),
(TRUE,  'Nimal Silva',      'pass456',     'Technician', 'nimal_s'),
(FALSE, 'Sunil Fernando',   'pass789',     'Manager',    'sunil_f');

INSERT INTO customer (customer_id, fullname, email, phone_number, address) VALUES
('CUST-0001', 'Kasun Perera',           'kasun.p@gmail.com',      '0771234567', 'No 12, Galle Road, Colombo 03'),
('CUST-0002', 'Nimal Silva',            'nimal.silva@yahoo.com',  '0719876543', '45/2, Kandy Road, Kadawatha'),
('CUST-0003', 'Tharindu Fernando',      'tharindu.f@hotmail.com', '0765554443', 'Block A, Majestic City, Colombo 04'),
('CUST-0004', 'Dilani Jayawardena',     'dilani.j@gmail.com',     '0723332221', '78, Main Street, Negombo'),
('CUST-0005', 'Chamara Wickramasinghe', 'chamara.w@gmail.com',    '0754445556', '102, Temple Road, Maharagama');

INSERT INTO repair (
    repairId, ServiceCharge, assignedTechnician, brand, customerId,
    deviceType, estimatedCompletionDate, model, receivedDate,
    serialNumber, technicianNotes
) VALUES
('REP-0001', 4500.00, 'Lahiru Silva',       'HP',     'CUST-0001', 'Laptop', '2026-12-03', 'Pavilion 15',    '2026-12-01', 'SN-HP-1001', 'Replaced cracked LCD panel and verified display output.'),
('REP-0002', 6000.00, 'Kavindu Rajapaksha', 'Dell',   'CUST-0002', 'Laptop', '2026-12-06', 'Latitude 5420',  '2026-12-03', 'SN-DL-1002', 'Battery installed; running charging cycle and keyboard test.'),
('REP-0003', 7500.00, 'Lahiru Silva',       'Apple',  'CUST-0003', 'Laptop', '2026-12-10', 'MacBook Air M1', '2026-12-06', 'SN-AP-1003', 'Awaiting spare IC approval for logic board repair.'),
('REP-0004', 4000.00, 'Sahan Madushanka',   'Lenovo', 'CUST-0004', 'Laptop', '2026-12-11', 'IdeaPad 3',      '2026-12-09', 'SN-LN-1004', 'Upgraded storage, cloned OS, and handed over to customer.'),
('REP-0005', 4500.00, 'Kavindu Rajapaksha', 'Asus',   'CUST-0005', 'Laptop', '2026-12-15', 'VivoBook',       '2026-12-12', 'SN-AS-1005', 'Replaced loose charging port; steady 19V input confirmed.');

INSERT INTO manage_repair (
    repairId, customerName, device, repairStatus, assignedTechnician, serviceCharge, technicianNotes
) VALUES
('REP-0001', 'Chaminda Bandara',      'Dell Inspiron 15 (Laptop)',       'In Progress',          'Kasun Perera',      4500.00, 'Replacing keyboard and cleaning cooling fan.'),
('REP-0002', 'Nuwan Jayasinghe',      'Samsung Galaxy S23 (Smartphone)', 'Diagnosing',           'Nimal Silva',       1500.00, 'Checking display connector and battery drain.'),
('REP-0003', 'Kavindi Perera',        'HP Pavilion x360 (Laptop)',       'Ready for Collection', 'Tharindu Fernando', 7800.00, 'SSD upgraded and Windows freshly installed; tested OK.'),
('REP-0004', 'Shehan Wickramasinghe', 'Apple iPad Air (Tablet)',           'Received',             'Dilshan Jayawardena', 2500.00, 'Customer reported charging port loose; awaiting inspection.'),
('REP-0005', 'Sanduni Rathnayake',    'Epson EcoTank L3250 (Printer)',   'Collected',            'Kasun Perera',      3200.00, 'Printhead cleaned and ink system aligned; handed over.');

INSERT INTO spare_parts (
    category, partCode, compatible_model, part_name, quantity, reorder_level, supplier, unit_price
) VALUES
('Display',        'PRT-0001', 'HP Pavilion 15',   '15.6 FHD IPS Display Panel',  12, 4, 'Lanka Tech Wholesale',    14500.00),
('Battery',        'PRT-0002', 'Dell Latitude 5420', 'OEM 4-Cell Li-Ion Battery',    8, 3, 'Apex Parts Distribution',    9500.00),
('Motherboard IC', 'PRT-0003', 'MacBook Air M1',   'USB-C Power Controller IC',    3, 5, 'Silicon Components LK',      6800.00),
('Storage',        'PRT-0004', 'Lenovo IdeaPad 3', '512GB NVMe M.2 PCIe SSD',     20, 5, 'Metro IT Supply',            11500.00),
('Charging Port',  'PRT-0005', 'Asus VivoBook',    'DC Charging Jack Assembly',    2, 4, 'Lanka Tech Wholesale',     3200.00),
('Display',        'SCR-IP11', 'iPhone 11',        'iPhone 11 LCD Screen',        15, 5, 'TechParts Ltd',              12500.00);

INSERT INTO part_allocation (
    allocateNote, allocatedQty, allocationId, deviceAndCustomer,
    lineTotal, partName, repairId, stock, unitPrice
) VALUES
('Replaced cracked LCD panel',          '1', 'ALC-0001', 'HP Pavilion 15 - Kasun Perera',           14500.00, '15.6 FHD IPS Display Panel',  'REP-0001', 12, 14500.00),
('Installed new original battery',      '2', 'ALC-0002', 'Dell Latitude 5420 - Nimal Silva',        19000.00, 'OEM 4-Cell Li-Ion Battery',   'REP-0002',  8,  9500.00),
('Replaced power controller component', '1', 'ALC-0003', 'MacBook Air M1 - Tharindu Fernando',      26500.00, 'USB-C Power Controller IC',   'REP-0003',  3, 26500.00),
('Upgraded storage drive',              '1', 'ALC-0004', 'Lenovo IdeaPad 3 - Dilani Jayawardena',    8500.00, '512GB NVMe M.2 PCIe SSD',    'REP-0004', 20,  8500.00),
('Replaced charging port assembly',     '1', 'ALC-0005', 'Asus VivoBook - Chamara Wickramasinghe',    12000.00, 'DC Charging Jack Assembly',   'REP-0005',  2, 12000.00);

INSERT INTO invoice_payment (
    invoice_id, repair_id, customer_device, parts_total, service_fee,
    discount, net_total, paid_amount, balance_amount, payment_method,
    payment_status, notes
) VALUES
('INV-0001', 'REP-0001', 'Kasun Perera - HP Pavilion 15',           14500.00, 4500.00,  500.00, 18500.00, 18500.00,     0.00, 'Cash',               'Paid',           'Screen replacement completed and paid in full.'),
('INV-0002', 'REP-0002', 'Nimal Silva - Dell Latitude 5420',        19000.00, 6000.00, 1000.00, 24000.00, 15000.00,  9000.00, 'Card (Visa / Master)', 'Partially Paid', 'Battery and keyboard serviced; balance due on pickup.'),
('INV-0003', 'REP-0003', 'Tharindu Fernando - MacBook Air M1',      26500.00, 7500.00, 1500.00, 32500.00,     0.00, 32500.00, 'Bank Transfer',      'Pending',        'Logic board diagnostic and power IC repair.'),
('INV-0004', 'REP-0004', 'Dilani Jayawardena - Lenovo IdeaPad 3',    8500.00, 4000.00,  500.00, 12000.00, 12000.00,     0.00, 'Cash',               'Paid',           'SSD upgrade and OS clean install.'),
('INV-0005', 'REP-0005', 'Chamara Wickramasinghe - Asus VivoBook', 12000.00, 4500.00,  500.00, 16000.00, 10000.00,  6000.00, 'QR / LankaPay',      'Partially Paid', 'Charging port replaced; remaining balance pending.');

INSERT INTO repair_history (
    repair_id, customer_name, device_model, technician, status,
    completed_date, parts_used, total_cost, payment_summary, service_notes
) VALUES
('REP-0001', 'Kasun Perera',           'HP Pavilion 15', 'Lahiru Silva',       'Completed',   '2026-12-03', '15.6 FHD IPS Display',         18500.00, 'Paid (INV-0001 - Cash)',               'Replaced cracked LCD panel and verified display output.'),
('REP-0002', 'Nimal Silva',            'Dell Latitude 5420', 'Kavindu Rajapaksha', 'Delivered',   '2026-12-06', 'OEM 4-Cell Battery',           24000.00, 'Partially Paid (INV-0002 - Card)',   'Battery installed; keyboard tested and device handed over.'),
('REP-0003', 'Tharindu Fernando',      'MacBook Air M1', 'Lahiru Silva',       'In Progress', '2026-12-10', 'USB-C Power Controller IC',    32500.00, 'Pending (INV-0003 - Bank Transfer)', 'Power IC replaced; running stability diagnostics.'),
('REP-0004', 'Dilani Jayawardena',     'Lenovo IdeaPad 3', 'Sahan Madushanka',   'Delivered',   '2026-12-11', '512GB NVMe SSD',               12000.00, 'Paid (INV-0004 - Cash)',               'Upgraded storage, cloned OS, and handed over to customer.'),
('REP-0005', 'Chamara Wickramasinghe', 'Asus VivoBook',  'Kavindu Rajapaksha', 'Completed',   '2026-12-14', 'DC Charging Jack Assembly',    16000.00, 'Partially Paid (INV-0005 - QR)',     'Replaced loose charging port; steady 19V input confirmed.');

INSERT INTO report_snapshots (
    report_id, report_type, reference_id, record_date, category_or_customer,
    description, status, amount, collected_amount, pending_amount
) VALUES
('SNAP-0001', 'Saved Snapshots', 'INV-0001', '2026-12-01', 'Kasun Perera - HP Pavilion 15',           'Repair: REP-0001 (Cash)',           'Paid',           18500.00, 18500.00,     0.00),
('SNAP-0002', 'Saved Snapshots', 'INV-0002', '2026-12-04', 'Nimal Silva - Dell Latitude 5420',        'Repair: REP-0002 (Card)',           'Partially Paid', 24000.00, 15000.00,  9000.00),
('SNAP-0003', 'Saved Snapshots', 'INV-0003', '2026-12-07', 'Tharindu Fernando - MacBook Air M1',      'Repair: REP-0003 (Bank Transfer)',  'Pending',        32500.00,     0.00, 32500.00),
('SNAP-0004', 'Saved Snapshots', 'INV-0004', '2026-12-10', 'Dilani Jayawardena - Lenovo IdeaPad 3',    'Repair: REP-0004 (Cash)',           'Paid',           12000.00, 12000.00,     0.00),
('SNAP-0005', 'Saved Snapshots', 'INV-0005', '2026-12-13', 'Chamara Wickramasinghe - Asus VivoBook', 'Repair: REP-0005 (QR / LankaPay)',  'Partially Paid', 16000.00, 10000.00,  6000.00);