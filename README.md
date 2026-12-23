# StyleCart – Product Search & Filtering System

A Java-based console e-commerce application inspired by online shopping platforms, developed to simulate essential shopping functionalities.

This project demonstrates Object-Oriented Programming (OOP), product management, searching, filtering, sorting, shopping cart operations, and checkout functionality using Core Java.

## Features

- Product search by ID, name, brand, category, and keyword
- Filter products by price, brand, category, size, and colour
- Sort products by price, rating, and discount
- Add and remove products from the shopping cart
- Update product quantities
- Calculate discounted prices and cart totals
- Checkout with stock validation
- Input validation and exception handling

## Application Preview

### Main Menu

![StyleCart Homepage](screenshots/stylecart-homepage.png)

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- IntelliJ IDEA
- Git and GitHub

## Project Structure

```text
StyleCart/
│
├── src/
│   ├── Main.java
│   ├── StyleCart.java
│   ├── Product.java
│   ├── Brand.java
│   ├── Category.java
│   ├── Size.java
│   ├── Search.java
│   ├── Filter.java
│   ├── Sort.java
│   ├── Cart.java
│   └── CartItem.java
│
├── screenshots/
│   └── stylecart-homepage.png
│
├── README.md
└── .gitignore
```

## Installation and Execution

### Prerequisites

- Java Development Kit (JDK 17 or above)
- IntelliJ IDEA or any Java-compatible IDE

### Steps to Run

1. Clone the repository:

```bash
git clone https://github.com/amitprajapati064/StyleCart.git
```

2. Open the project in IntelliJ IDEA.
3. Ensure the JDK is properly configured.
4. Navigate to `src/Main.java`.
5. Run the `main()` method to start the application.

## Application Menu

```text
================================
       WELCOME TO STYLECART
================================
1. Search Product
2. Filter Products
3. Sort Products
4. Shopping Cart
5. Exit
```

## Core Java and OOP Concepts

This project demonstrates the following Java concepts:

- **Classes and Objects:** Separate classes for products, searching, filtering, sorting, and cart management.
- **Encapsulation:** Private data members with controlled access through methods.
- **Constructors:** Initializing objects with valid product and cart information.
- **Arrays:** Managing the product catalogue.
- **ArrayList:** Dynamically managing shopping cart items and search/filter results.
- **Methods:** Dividing application functionality into reusable methods.
- **Exception Handling:** Handling invalid inputs and preventing application crashes.
- **Enums:** Representing predefined brands, categories, and sizes.
- **Java Collections:** Using ArrayList and Arrays utilities.
- **BigDecimal:** Performing accurate monetary calculations.

## Future Enhancements

The following features are planned for future versions:

- User registration and login authentication
- Wishlist functionality
- Coupon and discount code management
- Product reviews and ratings
- Order history and tracking
- Database integration using MySQL and JDBC
- File handling for persistent product and cart data
- Web-based frontend using Angular and CSS

## Author

**Amit Kumar Prajapati**

- GitHub: [@amitprajapati064](https://github.com/amitprajapati064)

---

*This project was developed as a hands-on Java application to strengthen Core Java, Object-Oriented Programming, and problem-solving skills.*