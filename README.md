# Restaurant Menu Ordering System (Java)

## 📌 Description
This project is a console-based Restaurant Menu Ordering System developed in Java.
It allows users to view a menu, select up to 5 dishes, calculate the total bill,
and apply a discount if the total exceeds a certain amount.

## ⚙️ Features
- Displays a restaurant menu with prices
- Allows the user to order up to 5 dishes
- Case-insensitive dish selection
- Stops ordering when the user enters `no`
- Calculates total bill automatically
- Applies a 5% discount for orders above 200

## 🛠️ Technologies Used
- Java
- Arrays
- Loops & conditionals
- Scanner for user input

## 🧠 How the Program Works
1. The menu is displayed with dish names and prices.
2. The user enters dish names to order (maximum 5).
3. If the user types `no`, ordering stops.
4. The system checks if the dish exists.
5. The total price is calculated.
6. A discount is applied if the total ≥ 200.

## 💻 Code Overview
- `Dishes[]`: Stores available dish names.
- `Prices[]`: Stores prices corresponding to each dish.
- Loop logic ensures a maximum of 5 selections.
- Case-insensitive comparison for better user experience.

## ▶️ How to Run
1. Make sure Java is installed.
2. Compile the program:
   ```bash
   javac Menu.java
