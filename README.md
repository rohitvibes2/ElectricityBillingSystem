# Electricity Billing System ⚡

A comprehensive, desktop-based **Electricity Billing System** built using Java (Swing & AWT) and MySQL. This system provides a convenient way for utility administrators to manage customer connections and generate bills, and for customers to view, manage, and pay their electricity bills.

---

## 🚀 Features

### 👨‍💼 Admin Panel
* **New Customer Registration:** Register new utility customers and automatically assign randomly generated meter numbers.
* **Meter Information Setup:** Configure meter specifications (Meter Type, Location, Phase Code, and Bill Type).
* **Calculate Bill:** Input units consumed for a specific customer and month, automatically computing the bill amount based on current tax/tariff rates.
* **Customer Details Directory:** View, search, and print list of all registered customers.
* **Deposit Details:** Check historical billing and deposit statuses.

### 👤 Customer Panel
* **View Profile:** View personal details, registered email, phone, and meter status.
* **Update Information:** Keep personal contact and address information up to date.
* **Generate Bill:** View and print detailed invoices/bills for any month.
* **Pay Bill:** View current monthly bill details and status, with simulated redirection to a payment gateway (PhonePe).
* **Bill Details:** View the complete historical breakdown of bills.

### 🛠️ General Utilities
* **Notepad shortcut:** Quickly launch the system's native text editor.
* **Calculator shortcut:** Launch the system calculator for auxiliary calculations.

---

## 🛠️ Technology Stack & Dependencies

* **Core Language:** Java (JDK 8 or higher)
* **GUI Framework:** Java Swing & AWT (Abstract Window Toolkit)
* **Database:** MySQL Server
* **Database Driver:** JDBC MySQL Connector (`mysql-connector-j` or `mysql-connector-java` jar)
* **Data Binding Library:** `rs2xml` jar (`net.proteanit.sql.DbUtils` for rendering database tables directly inside Swing tables)

---

## 🗄️ Database Setup

The application connects to a MySQL database named `bill_system` on `localhost:3306`. Follow these SQL commands to set up the necessary database schemas:

```sql
-- 1. Create the database
CREATE DATABASE bill_system;
USE bill_system;

-- 2. Create the Signup table (handles user accounts and credentials)
CREATE TABLE Signup (
    meter_no VARCHAR(20),
    username VARCHAR(30),
    name VARCHAR(50),
    password VARCHAR(30),
    usertype VARCHAR(20)
);

-- 3. Create the new_customer table (holds customer profiles)
CREATE TABLE new_customer (
    name VARCHAR(50),
    meter_no VARCHAR(20) PRIMARY KEY,
    address VARCHAR(100),
    city VARCHAR(50),
    state VARCHAR(50),
    email VARCHAR(50),
    phone VARCHAR(20)
);

-- 4. Create the meter_info table (holds meter configuration details)
CREATE TABLE meter_info (
    meter_no VARCHAR(20) PRIMARY KEY,
    meter_location VARCHAR(20),
    meter_type VARCHAR(20),
    phase_code VARCHAR(10),
    bill_type VARCHAR(20),
    days VARCHAR(10)
);

-- 5. Create the tax table (stores constant rates for bill calculation)
CREATE TABLE tax (
    cost_per_unit VARCHAR(10),
    meter_rent VARCHAR(10),
    service_charge VARCHAR(10),
    swacch_bharat VARCHAR(10),
    fixed_tax VARCHAR(10)
);

-- 6. Insert baseline tariff rates (required for calculate_bill to function)
INSERT INTO tax VALUES ('9', '47', '22', '6', '18');

-- 7. Create the bill table (records monthly unit consumption and payment statuses)
CREATE TABLE bill (
    meter_no VARCHAR(20),
    month VARCHAR(20),
    unit VARCHAR(10),
    total_bill VARCHAR(15),
    status VARCHAR(15)
);
```

> [!NOTE]
> Update the database connection credentials (username & password) inside the `database.java` constructor to match your local MySQL configuration:
> ```java
> connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bill_system", "YOUR_USERNAME", "YOUR_PASSWORD");
> ```

---

## 📂 Project Structure

```text
ElectricityBillingSystem/
├── src/
│   ├── electricity/
│   │   └── billing/
│   │       └── system/
│   │           ├── database.java          # JDBC Database connection class
│   │           ├── splash.java            # Landing Splash screen
│   │           ├── Login.java             # Login portal (Admin / Customer)
│   │           ├── Signup.java            # Account creation portal
│   │           ├── main_class.java        # Dashboard/Main navigation window
│   │           ├── newCustomer.java       # Add customer form (Admin)
│   │           ├── meterinfo.java         # Add meter specs form (Admin)
│   │           ├── customer_details.java  # View/print customer table (Admin)
│   │           ├── deposit_details.java   # View payment tables (Admin)
│   │           ├── calculate_bill.java    # Bill calculation utility (Admin)
│   │           ├── view_information.java  # View profile (Customer)
│   │           ├── update_information.java# Edit profile details (Customer)
│   │           ├── pay_bill.java          # Pay current bill (Customer)
│   │           ├── payment_bill.java      # Payment portal simulation (Customer)
│   │           ├── bill_details.java      # Billing history table (Customer)
│   │           └── generate_bill.java     # Generate monthly PDF-like invoice
│   └── icon/                              # Image assets for the GUI panels
├── ElectricityBillingSystem.iml           # IntelliJ IDEA module configuration
└── README.md                              # This file
```

---

## 🏃 How to Run

1. Clone this repository:
   ```bash
   git clone https://github.com/rohitvibes2/ElectricityBillingSystem.git
   ```
2. Open the project in your favorite IDE (IntelliJ IDEA or Eclipse).
3. Set up the local MySQL database using the commands in the **Database Setup** section.
4. Ensure the MySQL JDBC Connector `.jar` and the `rs2xml.jar` libraries are added to the project's Build Path (Dependencies).
5. Compile and run `splash.java` to start the application.

---

## 🤝 Contributing

Contributions are welcome! Please feel free to open a Pull Request or report bugs via the Issues page.

---

## 📄 License

This project is licensed under the MIT License.
