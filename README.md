SmartShop – Java Product Management System
=
A console-based shopping system built using Java and Data Structures.
This project demonstrates how core DSA concepts like Lists, Searching, Sorting, and Hashing can be applied in a real-world application such as an online shopping cart.
The system allows users to view products, search items, add products to cart, view cart, and sort products by price through a simple menu-driven interface.Features

📦 View available products
=

🔍 Search product by name
🛒 Add products to cart
📋 View shopping cart
💰 Calculate total cart price
📊 Sort products by price
🧾 Menu-driven console system

🧠 Data Structures & Algorithms Used
=
Concept	Implementation
Lists (ArrayList)	Stores all products dynamically
Searching Algorithm	Linear Search for product search
Hashing	HashMap used for shopping cart
Sorting	Collections.sort() with Comparator
Traversal	Looping through product list
Menu Processing	Sequential user operation handling

⚙️ Technologies Used
Java
=
DSA Concepts
Collections Framework
Scanner Class (User Input)


System Architecture
=
User
  │
  ▼
Console Menu System
  │
  ├── View Products
  ├── Search Product
  ├── Add to Cart
  ├── View Cart
  └── Sort Products
        │
        ▼

 Project Structure
 =
Data Structures
(ArrayList, HashMap)
SmartShop
│
├── Main.java
│
├── Product Class
│    ├── id
│    ├── name
│    ├── category
│    ├── price
│    └── rating
│
└── Functions
     ├── addProducts()
     ├── showProducts()
     ├── searchProduct()
     ├── addToCart()
     ├── viewCart()
     └── sortByPrice()
     
 How to Run the Project
     =
1️⃣ Clone the Repository
git clone https://github.com/your-username/smartshop-java.git

Open the folder
=
cd smartshop-java

3️⃣ Compile the program
=
javac Main.java
4️⃣ Run the program

example Menu
===== SMARTSHOP MENU =====

1 View Products
2 Search Product
3 Add to Cart
4 View Cart
5 Sort Products by Price
6 Exit

🎯 Learning Outcomes
=
This project helps understand:
Implementation of ArrayList for dynamic data storage
Linear Search algorithm for product lookup
HashMap for efficient cart management
Sorting using Comparator
Real-world use of DSA in applications

📌 Conclusion
=
The SmartShop Java project demonstrates how Data Structures and Algorithms can be applied to build a functional shopping system. It provides practical understanding of lists, searching, hashing, and sorting techniques while implementing a real-world inspired application.
