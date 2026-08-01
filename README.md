# 🍕 Pizza Bill Generator

A Java console application built using Object-Oriented Programming (OOP) concepts to calculate and generate itemized pizza bills based on customer customization.

---

## ✨ Features

- 🍕 **Pizza Types**: Choose between **Veg** (₹300) and **Non-Veg** (₹400) base pizzas.
- 🧀 **Extra Cheese**: Optional add-on (₹100).
- 🥓 **Extra Toppings**: Optional add-on (₹150).
- 🛍️ **Takeaway Option**: Optional paper bag / takeaway packaging charge (₹20).
- 📜 **Itemized Receipt**: Generates a breakdown of selected items and the total bill amount.

---

## 🚀 How to Run Locally

### Prerequisites
- Java Development Kit (JDK 8 or higher installed)

### Steps
1. Clone the repository:
   ```bash
   git clone https://github.com/BeingAdiiitya/Pizza-Bill-Generator.git
   cd Pizza-Bill-Generator
   ```
2. Compile the Java files:
   ```bash
   javac -d bin src/*.java
   ```
3. Run the application:
   ```bash
   java -cp bin Main
   ```

---

## 🧠 OOP Concepts Demonstrated

- **Encapsulation**: Private pricing variables and bill calculation methods.
- **Constructors**: Parameterized constructor to initialize base pizza type and price.
- **Inheritance** *(Upcoming / Deluxe Pizza)*: Extending base classes for pre-configured pizza variants.
