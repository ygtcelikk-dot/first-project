# E-Commerce Site Simulation

## Project Overview
This project is a simple e-commerce site simulation developed using Java. It demonstrates core Object-Oriented Programming (OOP) principles such as encapsulation, inheritance, and polymorphism. The program includes basic e-commerce functionalities such as managing a product catalog, adding/removing items to/from a shopping basket, processing payments, and handling shipments.

## How to Compile and Run the Program
1. Ensure you have Java JDK installed on your system (version 8 or higher).
2. Save all the provided `.java` files into the same directory.
3. Open a terminal or command prompt and navigate to the directory containing the files.
4. Compile the program using the following command:
   ```
   javac Main.java
   ```
5. Run the program with the command:
   ```
   java Main
   ```

## Features and Functionalities

### Core Classes
1. **Product**: Represents an item available in the store, with attributes such as product name, price, stock quantity, and item ID.
2. **ShoppingBasket**: Allows the user to add or remove products and calculates the total price of the items in the basket.
3. **Payment (Abstract Class)**: A base class for handling payments with two specific implementations:
   - `CreditCardPayment`: Processes payments via credit card.
   - `PayPalPayment`: Processes payments via PayPal.
4. **Shipment**: Collects and displays shipment details such as customer name and address.

### Program Flow
1. The user is presented with a menu to:
   - View available products.
   - Add products to the shopping basket.
   - Remove products from the shopping basket.
   - View the contents of the shopping basket.
   - Checkout and provide payment details.
2. Upon checkout, the user selects a payment method (credit card or PayPal) and enters the required details.
3. Shipment details are collected and displayed after payment is processed.

### Error Handling
- Prevents invalid inputs, such as selecting products with insufficient stock or entering negative quantities.
- Displays appropriate error messages for invalid product IDs or unsupported payment methods.

## Sample Output
```
Available Products:
Laptop (ID: 101) - Price: $1500.0, Stock: 10
Smartphone (ID: 102) - Price: $800.0, Stock: 20
Headphones (ID: 103) - Price: $200.0, Stock: 30
Screen (ID: 104) - Price: $500.0, Stock: 40

1. Add Product to Basket
2. Remove Product from Basket
3. View Basket
4. Checkout
5. Exit
Choose an option: 1

Enter Product ID to Add: 101
Enter Quantity: 2
Product added to the basket!

Shopping Basket:
Laptop (ID: 101) - Quantity: 2

Total Amount: $3000.0

Choose Payment Method:
1. Credit Card
2. PayPal
Choose an option: 1

Enter Credit Card Number: 1234567890123456
Processing credit card payment of $3000.0 using card: 1234567890123456

Enter Customer Name: John Doe
Enter Address: 123 Elm Street
Shipment Details:
Customer: John Doe
Address: 123 Elm Street

Thank you for shopping with us!
```

## OOP Concepts Applied
1. **Encapsulation**: Classes use private fields with public getter and setter methods.
2. **Inheritance**: The `Payment` class is an abstract superclass, and specific payment methods (`CreditCardPayment` and `PayPalPayment`) extend it.
3. **Polymorphism**: Payment processing is handled polymorphically through the `Payment` base class.

---

## Notes
This program was designed for educational purposes to practice OOP concepts and simulate an e-commerce system. It can be extended with additional features like database integration, GUI, or more complex payment and shipment systems.
