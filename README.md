# Car Dealership Management System (Java)

A Java-based **Object-Oriented Programming (OOP)** project that simulates a car dealership system.  
Includes inventory management, employee tracking, sales processing, and reporting.

---

## 📌 Features
- **Car Inventory** – Manage available cars with color, price, and payment method.
- **Employee Management** – Track employee sales and calculate salaries.
- **Sales Tracking** – Mark cars as sold, update sales records, and store results in files.
- **Enums for Colors & Payment Types** – Ensures type safety.
- **File I/O** – Saves dealership, employee, and sales data to text files.
- **Comparable & Sorting** – Sort employees by sales.

---

## 🛠️ Technologies
- **Language:** Java (JDK 17+)
- **Paradigm:** Object-Oriented Programming (OOP)
- **Core Concepts Used:**
  - Encapsulation
  - Inheritance
  - Polymorphism
  - Interfaces
  - Enums
  - File I/O
  - Collections (`Map`, `List`)

---

## 📂 Project Structure
src/
└─ project/hw4/
├─ cardealership/ # Core dealership classes
├─ employee/ # Employee-related classes
├─ enums/colors/ # Color enum
├─ enums/payments/ # Payment enum
docs/
└─ ex3answers.pdf # Documentation/answers
CarDealership.txt
Employee.txt
Sold.txt

---

## 🚀 How to Run
1. **Compile**  
   ```bash
   javac -d out $(find src -name "*.java")
Run
java -cp out project.hw4.cardealership.CarDealership
Make sure CarDealership.txt, Employee.txt, and Sold.txt are in the same folder you run the program from.