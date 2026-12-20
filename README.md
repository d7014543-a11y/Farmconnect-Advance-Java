# 🌾 FarmConnect – Farmer to Buyer Marketplace

### A Java-Based Console Application

## 📌 Project Overview

FarmConnect is a menu-driven Java console application designed to simplify the connection between farmers and buyers through a basic digital marketplace.

The application allows farmers to manage their agricultural product listings and inventory, while buyers can browse available products, search for specific items, filter products by category, sort products by price, and place orders.

The system also manages stock availability, calculates order totals, and maintains order records during application execution.

## 🎯 Project Objectives

- Simplify farmer product and inventory management.
- Provide buyers with an easy way to discover available products.
- Enable quantity-based product ordering.
- Maintain accurate stock availability.
- Track customer orders and sales.
- Apply Core Java and Object-Oriented Programming concepts in a practical application.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Concepts:** Object-Oriented Programming (OOP)
- **Collections:** List, Set, Map
- **Java Features:** Streams, Optional, Functional Interfaces
- **Testing Framework:** JUnit
- **Application Type:** Console-Based Application

## ✨ Key Features

### 👨‍🌾 Farmer Module

- Add new agricultural products.
- View available product listings.
- Update product stock quantities.
- Delete product listings.
- Calculate total inventory value.

### 🛒 Buyer Module

- View available products.
- Search products using Product ID.
- Filter products based on category.
- Sort products by price.
- Place orders based on available stock.
- View personal order history.
- View total sales information.

## ⚙️ Technical Highlights

### 1. Object-Oriented Programming

Uses separate model classes to represent application entities:

- Farmer
- Buyer
- Product
- Order

### 2. Service Layer Architecture

- ProductService – Handles product and inventory operations.
- OrderService – Manages order processing and related operations.

### 3. Java Collections

- List – Stores and manages product and order records.
- Set – Supports unique data management.
- Map – Supports key-value-based data handling.

### 4. Java Streams

Uses Java Streams for:

- Product filtering.
- Price-based sorting.
- Calculating totals.
- Processing product information.

### 5. Optional

Uses Optional to handle product lookup and order-related results safely.

### 6. Functional Interface

Implements a custom ProductFilter functional interface for flexible product filtering.

### 7. Unit Testing

Uses JUnit through ProductServiceTest to test core product management operations.

## 🔄 Order Processing Workflow

1. Buyer selects a product using its Product ID.
2. Buyer enters the required quantity.
3. System validates that the entered quantity is positive.
4. System checks whether the selected product exists.
5. System verifies sufficient stock availability.
6. If validation succeeds, the available stock is reduced.
7. An order is created with the calculated total amount and timestamp.
8. The order is recorded for future viewing during the application session.

## 🚀 How to Run the Project

### Prerequisites

- Java JDK installed.
- Java IDE such as Eclipse, IntelliJ IDEA, or VS Code.
- JUnit support for running unit tests.

### Steps

1. Clone the repository:

   ```bash
   git clone https://github.com/YOUR-USERNAME/FarmConnect-Java.git
   ```

2. Open the downloaded project in your Java IDE.

3. Check that all Java source files are available.

4. Compile the project.

5. Run the main application class.

6. Follow the console menu to access Farmer or Buyer operations.

7. Execute the JUnit test class `ProductServiceTest` to test product operations.

## 📚 Concepts Demonstrated

- Object-Oriented Programming.
- Encapsulation and modular class design.
- Java Collections Framework.
- Java Streams API.
- Optional class.
- Functional Interfaces.
- Product and inventory management.
- Order validation and processing.
- Unit testing using JUnit.

## ⚠️ Project Limitations

This version is a console-based, in-memory application.

Product and order information is stored in Java collections during runtime. Data is not permanently saved to a database or file, so records are not retained after the application terminates.

## 🎓 Learning Outcomes

Through this project, I strengthened my understanding of:

- Designing modular Java applications.
- Implementing real-world business logic.
- Managing data using Java Collections.
- Applying Streams and functional programming concepts.
- Validating product orders and stock availability.
- Writing unit tests using JUnit.
- Developing practical problem-solving skills.

## 👨‍💻 Author

**Dinesh K**

Aspiring Software Developer | Java | SQL | Full Stack Development

GitHub: https://github.com/d7014543-a11y

---

⭐ If you find this project useful, don't forget to star the repository!
