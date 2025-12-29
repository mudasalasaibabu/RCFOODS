# 🍽️ RCFOODS - Online Food Ordering System

<div align="center">

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![JSP](https://img.shields.io/badge/JSP-007396?style=for-the-badge&logo=java&logoColor=white)
![Servlets](https://img.shields.io/badge/Servlets-FF6C37?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Apache Tomcat](https://img.shields.io/badge/Apache_Tomcat-F8DC75?style=for-the-badge&logo=apache-tomcat&logoColor=black)
![MVC](https://img.shields.io/badge/Architecture-MVC-blue?style=for-the-badge)

**A Java-based online food ordering system built with MVC architecture**

*Experience seamless food ordering with restaurant browsing, cart management, and order tracking*

[Features](#-features) • [Architecture](#-architecture) • [Getting Started](#-getting-started) • [Database Design](#-database-design) • [Demo](#-demo)

</div>

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [Architecture](#-architecture)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Database Design](#-database-design)
- [Cart Implementation](#-cart-implementation)
- [Application Flow](#-application-flow)
- [Getting Started](#-getting-started)
- [Configuration](#-configuration)
- [Servlet Mappings](#-servlet-mappings)
- [Security](#-security)
- [Screenshots](#-screenshots)
- [Learning Outcomes](#-learning-outcomes)
- [Future Enhancements](#-future-enhancements)
- [Contributing](#-contributing)
- [Author](#-author)
- [License](#-license)

---

## 🎯 Overview

**RCFOODS** is a comprehensive online food ordering system developed using **Java MVC architecture**. The application simulates real-world food delivery platforms like Swiggy or Zomato, allowing users to browse restaurants, view menus, manage shopping carts, place orders securely, and track their order history.

This project demonstrates enterprise-level Java web application development with proper separation of concerns, session management, and database operations using JDBC.

### 🌟 Key Highlights

- ✅ **Pure Java MVC** - No frameworks, core Java concepts
- ✅ **Session Management** - Secure user authentication & cart handling
- ✅ **DAO Pattern** - Clean data access layer implementation
- ✅ **JDBC Operations** - SQL injection prevention with PreparedStatement
- ✅ **Real-world Flow** - Complete order lifecycle management
- ✅ **Scalable Design** - Easy to extend and maintain

### 🎥 Demo Credentials

```
User Login:
Email: demo@rcfoods.com
Password: demo123

Test Card for Payments:
Card Number: 4111-1111-1111-1111
CVV: 123
Expiry: 12/25
```

---

## ✨ Features

### 👤 User Features

- ✅ **User Registration & Login**
  - Secure authentication with password validation
  - Session-based user management
  - Profile management

- ✅ **Restaurant Browsing**
  - View all available restaurants
  - Filter by cuisine type
  - Restaurant ratings and details
  - Restaurant images

- ✅ **Menu Management**
  - View restaurant-specific menus
  - Food item details (name, price, ratings)
  - High-quality food images
  - Category-based menu organization

- ✅ **Shopping Cart**
  - Add items to cart
  - Increase/decrease quantity
  - Remove items from cart
  - Real-time price calculation
  - Session-based cart persistence
  - Duplicate prevention with Map structure

- ✅ **Order Placement**
  - Review cart before checkout
  - Multiple payment mode options:
    - Cash on Delivery
    - Card Payment
    - Online Payment
  - Order confirmation
  - Order summary display

- ✅ **Order History**
  - View all past orders
  - Order details with items
  - Order status tracking
  - Total amount paid
  - Order date and time

### 🔐 Security Features

- ✅ SQL Injection prevention (PreparedStatement)
- ✅ Session validation for protected pages
- ✅ Password encryption (can be enhanced)
- ✅ Input validation
- ✅ Secure session management

---

## 🏗️ Architecture

### MVC Pattern Implementation

```
┌─────────────────────────────────────────────────────────┐
│                        CLIENT                            │
│                    (Web Browser)                         │
└───────────────────────┬─────────────────────────────────┘
                        │ HTTP Request
                        ▼
┌─────────────────────────────────────────────────────────┐
│                    CONTROLLER                            │
│                    (Servlets)                            │
│  ┌──────────────────────────────────────────────────┐  │
│  │  • RestaurantServlet                             │  │
│  │  • MenuServlet                                   │  │
│  │  • CartServlet                                   │  │
│  │  • ConfirmOrderServlet                           │  │
│  │  • OrderHistoryServlet                           │  │
│  │  • SignInServlet                                 │  │
│  │  • SignUpServlet                                 │  │
│  │  • LogoutServlet                                 │  │
│  └──────────────────────────────────────────────────┘  │
└───────────────────────┬─────────────────────────────────┘
                        │ Business Logic
                        ▼
┌─────────────────────────────────────────────────────────┐
│                       MODEL                              │
│                (Business Logic & Data)                   │
│  ┌──────────────────────────────────────────────────┐  │
│  │  POJO Classes:                                   │  │
│  │  • User                                          │  │
│  │  • Restaurant                                    │  │
│  │  • Menu                                          │  │
│  │  • CartCreator                                   │  │
│  │  • CartItems                                     │  │
│  │  • Orders                                        │  │
│  │  • OrderItems                                    │  │
│  │  • OrderHistory                                  │  │
│  │  • Role                                          │  │
│  │  • Status                                        │  │
│  │  • ModeOfPayment                                 │  │
│  └──────────────────────────────────────────────────┘  │
│  ┌──────────────────────────────────────────────────┐  │
│  │  DAO Layer (Data Access):                       │  │
│  │  • UserDao                                       │  │
│  │  • RestaurantDao                                 │  │
│  │  • MenuDao                                       │  │
│  │  • OrderDao                                      │  │
│  │  • OrderItemsDao                                 │  │
│  │  • OrderHistoryDao                               │  │
│  └──────────────────────────────────────────────────┘  │
│  ┌──────────────────────────────────────────────────┐  │
│  │  DAO Implementation:                             │  │
│  │  • UserDaoImplementation                         │  │
│  │  • RestaurantDaoImplementation                   │  │
│  │  • MenuDaoImplementation                         │  │
│  │  • OrderDaoImplementation                        │  │
│  │  • OrderItemsDaoImplementation                   │  │
│  │  • OrderHistoryDaoImplementation                 │  │
│  └──────────────────────────────────────────────────┘  │
└───────────────────────┬─────────────────────────────────┘
                        │ JDBC
                        ▼
┌─────────────────────────────────────────────────────────┐
│                   DATABASE LAYER                         │
│                   (MySQL Database)                       │
│  ┌──────────────────────────────────────────────────┐  │
│  │  Tables:                                         │  │
│  │  • user                                          │  │
│  │  • restaurant                                    │  │
│  │  • menu                                          │  │
│  │  • orders                                        │  │
│  │  • order_items                                   │  │
│  │  • order_history                                 │  │
│  └──────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────┘
                        ▲
                        │ Query Results
                        ▼
┌─────────────────────────────────────────────────────────┐
│                       VIEW                               │
│                    (JSP Pages)                           │
│  ┌──────────────────────────────────────────────────┐  │
│  │  • index.jsp                                     │  │
│  │  • SignIn.jsp                                    │  │
│  │  • SignUp.jsp                                    │  │
│  │  • Restaurant.jsp                                │  │
│  │  • Menu.jsp                                      │  │
│  │  • Cart.jsp                                      │  │
│  │  • checkout.jsp                                  │  │
│  │  • ConfirmOrderServlet.jsp                       │  │
│  │  • ConformationOrder.jsp                         │  │
│  │  • orderHistory.jsp                              │  │
│  │  • Profile.jsp                                   │  │
│  └──────────────────────────────────────────────────┘  │
└───────────────────────┬─────────────────────────────────┘
                        │ HTTP Response
                        ▼
┌─────────────────────────────────────────────────────────┐
│                        CLIENT                            │
│                    (Web Browser)                         │
└─────────────────────────────────────────────────────────┘
```

### Component Breakdown

#### 📦 Model Layer

**POJO Classes** (Plain Old Java Objects)
- Data containers for entities
- Encapsulate business data
- Located in: `com.rcfood.model`

**DAO Interfaces** (Data Access Objects)
- Define data access contracts
- Abstract database operations
- Located in: `com.rcfood.dao`

**DAO Implementations**
- Implement database operations
- Use JDBC for MySQL connectivity
- Located in: `com.rcfood.daoimpl`

#### 🎮 Controller Layer

**Servlets**
- Handle HTTP requests
- Coordinate between Model and View
- Manage sessions
- Located in: `com.rcfood.controller`

#### 🎨 View Layer

**JSP Pages**
- Render dynamic HTML
- Display data to users
- Handle user inputs
- Located in: `webapp/`

---

## 🛠️ Tech Stack

### Backend Technologies

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 8+ | Core programming language |
| **Servlets** | 3.1+ | Request handling & routing |
| **JSP** | 2.3+ | Dynamic view rendering |
| **JDBC** | 4.0+ | Database connectivity |
| **Apache Tomcat** | 9.0+ | Web server & servlet container |

### Frontend Technologies

| Technology | Purpose |
|------------|---------|
| **HTML5** | Structure |
| **CSS3** | Styling |
| **JavaScript** | Client-side interactions |
| **Bootstrap** (Optional) | Responsive design |

### Database

| Technology | Purpose |
|------------|---------|
| **MySQL** | Relational database |
| **JDBC** | Database driver |

### Development Tools

| Tool | Purpose |
|------|---------|
| **Eclipse IDE** / **IntelliJ IDEA** | Development environment |
| **MySQL Workbench** | Database management |
| **Apache Maven** (Optional) | Dependency management |
| **Git** | Version control |

---

## 📁 Project Structure

```
RCFOODS/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com.rcfood/
│       │       │
│       │       ├── controller/                    # Servlet Controllers
│       │       │   ├── CartServlet.java          # Cart operations
│       │       │   ├── ConfirmOrderServlet.java  # Order confirmation
│       │       │   ├── LogoutServlet.java        # User logout
│       │       │   ├── MenuServlet.java          # Menu display
│       │       │   ├── OrderHistoryServlet.java  # Order history
│       │       │   ├── RestaurantServlet.java    # Restaurant listing
│       │       │   ├── SignInServlet.java        # User login
│       │       │   └── SignUpServlet.java        # User registration
│       │       │
│       │       ├── credentials/                   # Configuration
│       │       │   └── MyCredentials.java        # DB credentials
│       │       │
│       │       ├── dao/                          # DAO Interfaces
│       │       │   ├── MenuDao.java
│       │       │   ├── OrderDao.java
│       │       │   ├── OrderHistoryDao.java
│       │       │   ├── OrderItemsDao.java
│       │       │   ├── RestaurantDao.java
│       │       │   └── UserDao.java
│       │       │
│       │       ├── daoimpl/                      # DAO Implementations
│       │       │   ├── MenuDaoImplementation.java
│       │       │   ├── OrderDaoImplementation.java
│       │       │   ├── OrderHistoryDaoImplementation.java
│       │       │   ├── OrderItemsDaoImplementation.java
│       │       │   ├── RestaurantDaoImplementation.java
│       │       │   └── UserDaoImplementation.java
│       │       │
│       │       └── model/                        # POJO Classes
│       │           ├── CartCreator.java          # Cart management
│       │           ├── CartItems.java            # Cart item entity
│       │           ├── Menu.java                 # Menu entity
│       │           ├── ModeOfPayment.java        # Payment enum
│       │           ├── OrderHistory.java         # Order history entity
│       │           ├── OrderItems.java           # Order item entity
│       │           ├── Orders.java               # Order entity
│       │           ├── Restaurant.java           # Restaurant entity
│       │           ├── Role.java                 # User role enum
│       │           ├── Status.java               # Order status enum
│       │           └── User.java                 # User entity
│       │
│       └── webapp/                               # Web Content
│           ├── META-INF/
│           │   └── MANIFEST.MF
│           │
│           ├── WEB-INF/
│           │   └── web.xml                       # Deployment descriptor
│           │
│           ├── RCFoodsImages/                    # Static images
│           │   ├── restaurant1.jpg
│           │   ├── food1.jpg
│           │   └── ...
│           │
│           ├── Cart.jsp                          # Shopping cart page
│           ├── checkout.jsp                      # Checkout page
│           ├── ConfirmOrderServlet.jsp           # Order confirmation
│           ├── ConformationOrder.jsp             # Order success page
│           ├── index.jsp                         # Home page
│           ├── Menu.jsp                          # Menu display page
│           ├── orderHistory.jsp                  # Order history page
│           ├── Profile.jsp                       # User profile page
│           ├── Restaurant.jsp                    # Restaurant listing page
│           ├── SignIn.jsp                        # Login page
│           └── SignUp.jsp                        # Registration page
│
├── build/                                        # Compiled classes
│
├── Libraries/                                    # External JARs
│   ├── mysql-connector-java-x.x.x.jar
│   └── servlet-api.jar
│
└── README.md                                     # This file
```

### Directory Explanation

#### 📂 **src/main/java/com.rcfood/**

**controller/** - Servlet Controllers
- Handle HTTP requests (GET/POST)
- Manage user sessions
- Route to appropriate views
- Coordinate business logic

**credentials/** - Configuration
- Database connection details
- Application constants
- Configuration management

**dao/** - Data Access Object Interfaces
- Define data operations contracts
- Abstract database layer
- Enable easy testing & mocking

**daoimpl/** - DAO Implementations
- Implement JDBC operations
- Execute SQL queries
- Handle database transactions
- Use PreparedStatement for security

**model/** - POJO Classes
- Represent database entities
- Contain business logic
- Getters and setters
- Enum classes for constants

#### 📂 **src/main/webapp/**

**META-INF/** - Metadata
- Manifest file
- Deployment information

**WEB-INF/** - Protected Resources
- web.xml (Deployment descriptor)
- Configuration files
- Not directly accessible from browser

**RCFoodsImages/** - Static Assets
- Restaurant images
- Food item images
- UI icons

**JSP Files** - View Layer
- Dynamic HTML pages
- User interface
- Form handling
- Data display

---

## 🗃️ Database Design

### Database Schema

```sql
-- Database Name: rcfoods
```

### 📊 Entity Relationship Diagram

```
┌─────────────┐         ┌─────────────┐         ┌─────────────┐
│    User     │         │ Restaurant  │         │    Menu     │
├─────────────┤         ├─────────────┤         ├─────────────┤
│ userId (PK) │         │restaurantId │         │  menuId(PK) │
│ userName    │         │    (PK)     │         │    name     │
│ email       │         │    name     │         │   price     │
│ password    │         │ cuisineType │         │restaurant_id│
│ phoneNumber │         │  ratings    │         │   ratings   │
│  address    │         │  imagePath  │         │  imagePath  │
│    role     │         │  isActive   │         │  isActive   │
└──────┬──────┘         └──────┬──────┘         └──────┬──────┘
       │                       │                       │
       │                       │                       │
       │                       └───────────┬───────────┘
       │                                   │
       │                             (Foreign Key)
       │                                   │
       └───────────────┬───────────────────┘
                       │
                       │
              ┌────────┴────────┐
              │                 │
      ┌───────▼───────┐  ┌──────▼──────┐
      │    Orders     │  │ OrderItems  │
      ├───────────────┤  ├─────────────┤
      │ orderId (PK)  │  │orderItemId  │
      │restaurant_id  │  │  (PK)       │
      │   user_id     │◄─┤ order_id(FK)│
      │ totalAmount   │  │  menu_id(FK)│
      │ paymentMode   │  │    name     │
      │   status      │  │  quantity   │
      │  orderDate    │  │   price     │
      └───────┬───────┘  └─────────────┘
              │
              │
      ┌───────▼───────┐
      │ OrderHistory  │
      ├───────────────┤
      │orderHistoryId │
      │    (PK)       │
      │  order_id(FK) │
      │   user_id(FK) │
      └───────────────┘
```

### 📋 Table Schemas

#### 1. **user** Table

```sql
CREATE TABLE user (
    userId INT PRIMARY KEY AUTO_INCREMENT,
    userName VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    phoneNumber VARCHAR(15),
    address TEXT,
    role ENUM('CUSTOMER', 'ADMIN', 'DELIVERY_PARTNER') DEFAULT 'CUSTOMER',
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updatedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Indexes
CREATE INDEX idx_user_email ON user(email);
CREATE INDEX idx_user_role ON user(role);
```

**Columns:**
- `userId`: Primary key, auto-increment
- `userName`: User's full name
- `email`: Unique email for login
- `password`: Encrypted password (consider bcrypt)
- `phoneNumber`: Contact number
- `address`: Delivery address
- `role`: User role (Customer/Admin)

#### 2. **restaurant** Table

```sql
CREATE TABLE restaurant (
    restaurantId INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    cuisineType VARCHAR(50),
    deliveryTime VARCHAR(20),
    ratings DECIMAL(2,1) DEFAULT 0.0,
    imagePath VARCHAR(255),
    isActive BOOLEAN DEFAULT TRUE,
    address TEXT,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Indexes
CREATE INDEX idx_restaurant_cuisine ON restaurant(cuisineType);
CREATE INDEX idx_restaurant_ratings ON restaurant(ratings);
```

**Columns:**
- `restaurantId`: Primary key
- `name`: Restaurant name
- `cuisineType`: Type of cuisine (Italian, Chinese, etc.)
- `deliveryTime`: Estimated delivery time
- `ratings`: Average rating (0.0 to 5.0)
- `imagePath`: Path to restaurant image
- `isActive`: Whether restaurant is currently accepting orders

#### 3. **menu** Table

```sql
CREATE TABLE menu (
    menuId INT PRIMARY KEY AUTO_INCREMENT,
    restaurantId INT NOT NULL,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    ratings DECIMAL(2,1) DEFAULT 0.0,
    imagePath VARCHAR(255),
    isAvailable BOOLEAN DEFAULT TRUE,
    category VARCHAR(50),
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (restaurantId) REFERENCES restaurant(restaurantId) ON DELETE CASCADE
);

-- Indexes
CREATE INDEX idx_menu_restaurant ON menu(restaurantId);
CREATE INDEX idx_menu_category ON menu(category);
CREATE INDEX idx_menu_price ON menu(price);
```

**Columns:**
- `menuId`: Primary key
- `restaurantId`: Foreign key to restaurant
- `name`: Food item name
- `description`: Item description
- `price`: Item price
- `ratings`: Item rating
- `imagePath`: Food item image
- `isAvailable`: Stock availability
- `category`: Food category (Starter, Main Course, Dessert)

#### 4. **orders** Table

```sql
CREATE TABLE orders (
    orderId INT PRIMARY KEY AUTO_INCREMENT,
    userId INT NOT NULL,
    restaurantId INT NOT NULL,
    totalAmount DECIMAL(10,2) NOT NULL,
    paymentMode ENUM('COD', 'CARD', 'ONLINE', 'WALLET') NOT NULL,
    status ENUM('PENDING', 'CONFIRMED', 'PREPARING', 'OUT_FOR_DELIVERY', 'DELIVERED', 'CANCELLED') DEFAULT 'PENDING',
    orderDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    deliveryAddress TEXT,
    FOREIGN KEY (userId) REFERENCES user(userId) ON DELETE CASCADE,
    FOREIGN KEY (restaurantId) REFERENCES restaurant(restaurantId)
);

-- Indexes
CREATE INDEX idx_orders_user ON orders(userId);
CREATE INDEX idx_orders_restaurant ON orders(restaurantId);
CREATE INDEX idx_orders_status ON orders(status);
CREATE INDEX idx_orders_date ON orders(orderDate);
```

**Columns:**
- `orderId`: Primary key
- `userId`: Foreign key to user
- `restaurantId`: Foreign key to restaurant
- `totalAmount`: Total order cost
- `paymentMode`: Payment method (COD, Card, Online, Wallet)
- `status`: Order status (Pending, Confirmed, Delivered, etc.)
- `orderDate`: When order was placed
- `deliveryAddress`: Delivery location

#### 5. **order_items** Table

```sql
CREATE TABLE order_items (
    orderItemId INT PRIMARY KEY AUTO_INCREMENT,
    orderId INT NOT NULL,
    menuId INT NOT NULL,
    name VARCHAR(100) NOT NULL,
    quantity INT NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (orderId) REFERENCES orders(orderId) ON DELETE CASCADE,
    FOREIGN KEY (menuId) REFERENCES menu(menuId)
);

-- Indexes
CREATE INDEX idx_orderitems_order ON order_items(orderId);
CREATE INDEX idx_orderitems_menu ON order_items(menuId);
```

**Columns:**
- `orderItemId`: Primary key
- `orderId`: Foreign key to orders
- `menuId`: Foreign key to menu
- `name`: Item name (denormalized for history)
- `quantity`: Number of items ordered
- `price`: Price per item
- `subtotal`: quantity × price

#### 6. **order_history** Table

```sql
CREATE TABLE order_history (
    orderHistoryId INT PRIMARY KEY AUTO_INCREMENT,
    orderId INT NOT NULL,
    userId INT NOT NULL,
    viewedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (orderId) REFERENCES orders(orderId) ON DELETE CASCADE,
    FOREIGN KEY (userId) REFERENCES user(userId) ON DELETE CASCADE
);

-- Indexes
CREATE INDEX idx_orderhistory_user ON order_history(userId);
CREATE INDEX idx_orderhistory_order ON order_history(orderId);
```

**Columns:**
- `orderHistoryId`: Primary key
- `orderId`: Foreign key to orders
- `userId`: Foreign key to user
- `viewedAt`: When user viewed this order

### 🔗 Relationships

1. **User ↔ Orders**: One-to-Many
   - One user can place multiple orders

2. **Restaurant ↔ Menu**: One-to-Many
   - One restaurant has multiple menu items

3. **Restaurant ↔ Orders**: One-to-Many
   - One restaurant can receive multiple orders

4. **Orders ↔ OrderItems**: One-to-Many
   - One order contains multiple items

5. **Menu ↔ OrderItems**: One-to-Many
   - One menu item can be in multiple orders

6. **Orders ↔ OrderHistory**: One-to-One
   - Each order has one history entry

### 📝 Sample Data Insertion

```sql
-- Insert Sample Users
INSERT INTO user (userName, email, password, phoneNumber, address, role) VALUES
('John Doe', 'john@example.com', 'password123', '9876543210', '123 Main St', 'CUSTOMER'),
('Admin User', 'admin@rcfoods.com', 'admin123', '9876543211', 'Admin Address', 'ADMIN');

-- Insert Sample Restaurants
INSERT INTO restaurant (name, cuisineType, deliveryTime, ratings, imagePath) VALUES
('Taste of India', 'Indian', '30-40 mins', 4.5, 'images/indian_restaurant.jpg'),
('Pizza Paradise', 'Italian', '25-35 mins', 4.2, 'images/pizza_restaurant.jpg'),
('Chinese Dragon', 'Chinese', '35-45 mins', 4.7, 'images/chinese_restaurant.jpg');

-- Insert Sample Menu Items
INSERT INTO menu (restaurantId, name, description, price, ratings, imagePath, category) VALUES
(1, 'Butter Chicken', 'Creamy tomato-based chicken curry', 299.00, 4.8, 'images/butter_chicken.jpg', 'Main Course'),
(1, 'Garlic Naan', 'Soft bread with garlic', 49.00, 4.5, 'images/naan.jpg', 'Bread'),
(2, 'Margherita Pizza', 'Classic cheese pizza', 349.00, 4.6, 'images/margherita.jpg', 'Pizza'),
(3, 'Hakka Noodles', 'Stir-fried noodles', 199.00, 4.4, 'images/noodles.jpg', 'Noodles');
```

---

## 🛒 Cart Implementation

### Core Cart Logic

The shopping cart is one of the most critical features of RCFOODS. It's implemented using **HttpSession** and a custom **CartCreator** class.

### Why Map<Integer, CartItems>?

```java
public class CartCreator {
    private Map<Integer, CartItems> cart;
    
    public CartCreator() {
        this.cart = new HashMap<>();
    }
    
    // Add or update cart item
    public void addToCart(CartItems item) {
        if (cart.containsKey(item.getMenuId())) {
            // Item already exists - update quantity
            CartItems existing = cart.get(item.getMenuId());
            existing.setQuantity(existing.getQuantity() + item.getQuantity());
        } else {
            // New item - add to cart
            cart.put(item.getMenuId(), item);
        }
    }
}
```

### Benefits of Map Structure

1. **✅ Prevents Duplicates**
   - Using `menuId` as key ensures no duplicate entries
   - Same item updates quantity automatically

2. **✅ Fast Lookups**
   - O(1) time complexity for item retrieval
   - Efficient cart operations

3. **✅ Easy Updates**
   - Direct access using menuId
   - Simple quantity modifications

4. **✅ Clean Remove**
   - One-line item removal: `cart.remove(menuId)`

### Cart Operations

```java
// CartItems.java
public class CartItems {
    private int menuId;
    private String name;
    private int quantity;
    private double price;
    private int restaurantId;
    
    // Getters and setters
    public double getSubtotal() {
        return quantity * price;
    }
}

// CartCreator.java
public class CartCreator {
    private Map<Integer, CartItems> cart = new HashMap<>();
    
    // Add item to cart
    public void addToCart(CartItems item) {
        if (cart.containsKey(item.getMenuId())) {
            CartItems existing = cart.get(item.getMenuId());
            existing.setQuantity(existing.getQuantity() + item.getQuantity());
        } else {
            cart.put(item.getMenuId(), item);
        }
    }
    
    // Update quantity
    public void updateQuantity(int menuId, int quantity) {
        if (cart.containsKey(menuId)) {
            if (quantity <= 0) {
                cart.remove(menuId);
            } else {
                cart.get(menuId).setQuantity(quantity);
            }
        }
    }
    
    // Remove item
    public void removeItem(int menuId) {
        cart.remove(menuId);
    }
    
    // Get all items
    public Collection<CartItems> getAllItems() {
        return cart.values();
    }
    
    // Calculate total
    public double getTotalAmount() {
        return cart.values().stream()
                   .mapToDouble(CartItems::getSubtotal)
                   .sum();
    }
    
    // Clear cart
    public void clearCart() {
        cart.clear();
    }
    
    // Get item count
    public int getItemCount() {
        return cart.values().stream()
                   .mapToInt(CartItems::getQuantity)
                   .sum();
    }
}
```

### Session Management

```java
// In CartServlet.java
protected void doPost(HttpServletRequest request, HttpServletResponse response) {
    HttpSession session = request.getSession();
    
    // Get or create cart
    CartCreator cart = (CartCreator) session.getAttribute("cart");
    if (cart == null) {
        cart = new CartCreator();
        session.setAttribute("cart", cart);
    }
    
    // Add item to cart
    String action = request.getParameter("action");
    if ("add".equals(action)) {
        int menuId = Integer.parseInt(request.getParameter("menuId"));
        String name = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));
        
        CartItems item = new CartItems();
        item.setMenuId(menuId);
        item.setName(name);
        item.setPrice(price);
        item.setQuantity(quantity);
        item.setRestaurantId(restaurantId);
        
        cart.addToCart(item);
        session.setAttribute("cart", cart);
    }
    
    response.sendRedirect("Cart.jsp");
}
```

### Cart Persistence Flow

```
User Action          →  CartServlet    →  Session Storage
─────────────           ──────────         ──────────────
Add to Cart         →   addToCart()   →   cart object stored in session
Increase Quantity   →   updateQuantity() → cart updated in session
Remove Item         →   removeItem()  →   cart updated in session
Checkout            →   getAllItems() →   order created, cart cleared
```

---

## 🔄 Application Flow

### Complete User Journey

```
┌─────────────────────────────────────────────────────────────┐
│                    1. LANDING PAGE                           │
│                      (index.jsp)                             │
│                                                              │
│  ┌────────────┐              ┌────────────┐                │
│  │   Login    │              │  Register  │                │
│  └──────┬─────┘              └──────┬─────┘                │
└─────────┼────────────────────────────┼──────────────────────┘
          │                            │
          ▼                            ▼
┌─────────────────────┐      ┌─────────────────────┐
│  2. SIGN IN         │      │  2. SIGN UP         │
│   (SignIn.jsp)      │      │   (SignUp.jsp)      │
│                     │      │                     │
│  • Enter Email      │      │  • Enter Details    │
│  • Enter Password   │      │  • Create Account   │
│  • Submit           │      │  • Auto Login       │
└──────────┬──────────┘      └──────────┬──────────┘
           │                            │
           └──────────┬─────────────────┘
                      │
                      ▼
┌─────────────────────────────────────────────────────────────┐
│           3. AUTHENTICATION (SignInServlet)                  │
│                                                              │
│  • Validate credentials                                     │
│  • Create session                                           │
│  • Store User object in session                             │
│  • Redirect to restaurants                                  │
└──────────────────────────┬──────────────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────────────┐
│         4. BROWSE RESTAURANTS (Restaurant.jsp)               │
│                                                              │
│  • Display all restaurants                                  │
│  • Show cuisine type, ratings, delivery time                │
│  • Filter options (optional)                                │
│  • Click on restaurant to view menu                         │
└──────────────────────────┬──────────────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────────────┐
│            5. VIEW MENU (MenuServlet → Menu.jsp)             │
│                                                              │
│  • Display menu items for selected restaurant               │
│  • Show food name, price, ratings, image                    │
│  • Add to cart buttons                                      │
│  • Quantity selectors                                       │
└──────────────────────────┬──────────────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────────────┐
│           6. ADD TO CART (CartServlet)                       │
│                                                              │
│  • Retrieve/Create cart from session                        │
│  • Add item to cart (Map structure)                         │
│  • Update quantity if item exists                           │
│  • Store cart back in session                               │
└──────────────────────────┬──────────────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────────────┐
│           7. VIEW CART (Cart.jsp)                            │
│                                                              │
│  • Display all cart items                                   │
│  • Show individual prices                                   │
│  • Quantity controls (+/-)                                  │
│  • Remove item option                                       │
│  • Display total amount                                     │
│  • Proceed to checkout button                               │
└──────────────────────────┬──────────────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────────────┐
│           8. CHECKOUT (checkout.jsp)                         │
│                                                              │
│  • Review order summary                                     │
│  • Select payment mode:                                     │
│    - Cash on Delivery                                       │
│    - Card Payment                                           │
│    - Online Payment                                         │
│    - Wallet                                                 │
│  • Confirm delivery address                                 │
│  • Place order button                                       │
└──────────────────────────┬──────────────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────────────┐
│       9. CONFIRM ORDER (ConfirmOrderServlet)                 │
│                                                              │
│  Step 1: Validate Session                                   │
│  • Check if user is logged in                               │
│  • Check if cart is not empty                               │
│                                                              │
│  Step 2: Create Order                                       │
│  • Calculate total amount                                   │
│  • Insert into 'orders' table                               │
│  • Get generated orderId                                    │
│                                                              │
│  Step 3: Create Order Items                                 │
│  • Iterate through cart items                               │
│  • Insert each item into 'order_items' table                │
│  • Link to orderId                                          │
│                                                              │
│  Step 4: Create Order History                               │
│  • Insert record in 'order_history' table                   │
│                                                              │
│  Step 5: Clear Cart                                         │
│  • Remove cart from session                                 │
│                                                              │
│  Step 6: Redirect                                           │
│  • Forward to thank you page                                │
└──────────────────────────┬──────────────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────────────┐
│       10. ORDER CONFIRMATION (ConformationOrder.jsp)         │
│                                                              │
│  • Display success message                                  │
│  • Show order ID                                            │
│  • Display order details                                    │
│  • Estimated delivery time                                  │
│  • Payment mode confirmation                                │
│  • Links to:                                                │
│    - View order history                                     │
│    - Continue shopping                                      │
└──────────────────────────┬──────────────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────────────┐
│    11. ORDER HISTORY (OrderHistoryServlet → orderHistory.jsp)│
│                                                              │
│  • Fetch all orders for logged-in user                      │
│  • Display order details:                                   │
│    - Order ID                                               │
│    - Restaurant name                                        │
│    - Order date                                             │
│    - Total amount                                           │
│    - Payment mode                                           │
│    - Status                                                 │
│  • View order items (expandable)                            │
│  • Reorder option (optional)                                │
└─────────────────────────────────────────────────────────────┘
```

### Detailed Step-by-Step Flow

#### 1️⃣ User Registration & Login

**Registration Flow:**
```
User fills SignUp.jsp
    ↓
SignUpServlet receives data
    ↓
Validate input (email format, password strength)
    ↓
Check if email already exists (UserDao)
    ↓
Insert user into database
    ↓
Create session
    ↓
Store User object in session
    ↓
Redirect to restaurants
```

**Login Flow:**
```
User fills SignIn.jsp
    ↓
SignInServlet receives credentials
    ↓
UserDao.validateUser(email, password)
    ↓
If valid:
  - Retrieve User object
  - Create session
  - Store User in session
  - Redirect to Restaurant.jsp
If invalid:
  - Show error message
  - Stay on SignIn.jsp
```

#### 2️⃣ Restaurant Browsing

```
User clicks "Browse Restaurants"
    ↓
RestaurantServlet.doGet()
    ↓
RestaurantDao.getAllRestaurants()
    ↓
Execute: SELECT * FROM restaurant WHERE isActive = true
    ↓
Convert ResultSet to List<Restaurant>
    ↓
Set as request attribute
    ↓
Forward to Restaurant.jsp
    ↓
JSP iterates and displays restaurants
```

#### 3️⃣ Menu Viewing

```
User clicks on restaurant
    ↓
MenuServlet.doGet(restaurantId)
    ↓
MenuDao.getMenuByRestaurant(restaurantId)
    ↓
Execute: SELECT * FROM menu WHERE restaurantId = ? AND isAvailable = true
    ↓
Convert ResultSet to List<Menu>
    ↓
Set menu list and restaurant details as attributes
    ↓
Forward to Menu.jsp
    ↓
Display menu items with add-to-cart options
```

#### 4️⃣ Cart Management

**Add to Cart:**
```
User clicks "Add to Cart" on menu item
    ↓
CartServlet.doPost(action=add)
    ↓
Get/Create cart from session
    ↓
Create CartItems object with:
  - menuId
  - name
  - price
  - quantity
  - restaurantId
    ↓
cart.addToCart(item)
    ↓
If item exists:
  - Update quantity
Else:
  - Add new item
    ↓
Update cart in session
    ↓
Redirect to Cart.jsp or Menu.jsp
```

**Update Quantity:**
```
User changes quantity in cart
    ↓
CartServlet.doPost(action=update)
    ↓
Get cart from session
    ↓
cart.updateQuantity(menuId, newQuantity)
    ↓
If quantity = 0:
  - Remove item
Else:
  - Update quantity
    ↓
Update cart in session
    ↓
Redirect to Cart.jsp
```

#### 5️⃣ Order Placement

**Checkout:**
```
User clicks "Proceed to Checkout"
    ↓
Load checkout.jsp
    ↓
Display cart summary
    ↓
Show payment mode options
    ↓
User selects payment mode
    ↓
User clicks "Place Order"
    ↓
ConfirmOrderServlet.doPost()
```

**Order Confirmation:**
```
ConfirmOrderServlet receives request
    ↓
Validate session (user must be logged in)
    ↓
Get user from session
    ↓
Get cart from session
    ↓
Validate cart (not empty, items available)
    ↓
Calculate total amount
    ↓
Begin Transaction
    ↓
Step 1: Insert Order
  INSERT INTO orders (userId, restaurantId, totalAmount, paymentMode, status)
  VALUES (?, ?, ?, ?, 'PENDING')
    ↓
  Get generated orderId
    ↓
Step 2: Insert Order Items
  For each item in cart:
    INSERT INTO order_items (orderId, menuId, name, quantity, price, subtotal)
    VALUES (?, ?, ?, ?, ?, ?)
    ↓
Step 3: Insert Order History
  INSERT INTO order_history (orderId, userId)
  VALUES (?, ?)
    ↓
Commit Transaction
    ↓
Clear cart from session
    ↓
Set order details as request attributes
    ↓
Forward to ConformationOrder.jsp
```

#### 6️⃣ Order History

```
User clicks "Order History"
    ↓
OrderHistoryServlet.doGet()
    ↓
Get userId from session
    ↓
OrderHistoryDao.getOrdersByUser(userId)
    ↓
Execute complex query:
  SELECT o.*, r.name as restaurantName
  FROM orders o
  JOIN restaurant r ON o.restaurantId = r.restaurantId
  WHERE o.userId = ?
  ORDER BY o.orderDate DESC
    ↓
For each order:
  - Get order details
  - Get order items (OrderItemsDao)
    ↓
Build List<Orders> with nested List<OrderItems>
    ↓
Set as request attribute
    ↓
Forward to orderHistory.jsp
    ↓
Display orders in reverse chronological order
```

### Session Data Flow

```
Session Created (Login)
    ↓
session.setAttribute("user", userObject)
    ↓
User browses restaurants
    ↓
User adds items to cart
    ↓
session.setAttribute("cart", cartObject)
    ↓
Cart persists across pages
    ↓
User proceeds to checkout
    ↓
Order is confirmed
    ↓
Cart is cleared: session.removeAttribute("cart")
    ↓
User object remains in session
    ↓
User logs out
    ↓
session.invalidate()
```

---

## 🚀 Getting Started

### Prerequisites

Before you begin, ensure you have the following installed:

- ✅ **Java Development Kit (JDK)** 8 or higher
- ✅ **Apache Tomcat** 9.0 or higher
- ✅ **MySQL** 5.7 or higher
- ✅ **IDE** (Eclipse, IntelliJ IDEA, or NetBeans)
- ✅ **MySQL Workbench** (optional, for database management)
- ✅ **Git** (for version control)

### Installation Steps

#### 1️⃣ Clone the Repository

```bash
git clone https://github.com/yourusername/rcfoods.git
cd rcfoods
```

#### 2️⃣ Database Setup

**Create Database:**

```sql
-- Open MySQL Workbench or MySQL Command Line
CREATE DATABASE rcfoods;
USE rcfoods;
```

**Create Tables:**

```sql
-- Execute the SQL scripts in order:
-- 1. Create user table
CREATE TABLE user (
    userId INT PRIMARY KEY AUTO_INCREMENT,
    userName VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    phoneNumber VARCHAR(15),
    address TEXT,
    role ENUM('CUSTOMER', 'ADMIN') DEFAULT 'CUSTOMER',
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. Create restaurant table
CREATE TABLE restaurant (
    restaurantId INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    cuisineType VARCHAR(50),
    deliveryTime VARCHAR(20),
    ratings DECIMAL(2,1) DEFAULT 0.0,
    imagePath VARCHAR(255),
    isActive BOOLEAN DEFAULT TRUE,
    address TEXT,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 3. Create menu table
CREATE TABLE menu (
    menuId INT PRIMARY KEY AUTO_INCREMENT,
    restaurantId INT NOT NULL,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    ratings DECIMAL(2,1) DEFAULT 0.0,
    imagePath VARCHAR(255),
    isAvailable BOOLEAN DEFAULT TRUE,
    category VARCHAR(50),
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (restaurantId) REFERENCES restaurant(restaurantId) ON DELETE CASCADE
);

-- 4. Create orders table
CREATE TABLE orders (
    orderId INT PRIMARY KEY AUTO_INCREMENT,
    userId INT NOT NULL,
    restaurantId INT NOT NULL,
    totalAmount DECIMAL(10,2) NOT NULL,
    paymentMode ENUM('COD', 'CARD', 'ONLINE', 'WALLET') NOT NULL,
    status ENUM('PENDING', 'CONFIRMED', 'PREPARING', 'OUT_FOR_DELIVERY', 'DELIVERED', 'CANCELLED') DEFAULT 'PENDING',
    orderDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    deliveryAddress TEXT,
    FOREIGN KEY (userId) REFERENCES user(userId) ON DELETE CASCADE,
    FOREIGN KEY (restaurantId) REFERENCES restaurant(restaurantId)
);

-- 5. Create order_items table
CREATE TABLE order_items (
    orderItemId INT PRIMARY KEY AUTO_INCREMENT,
    orderId INT NOT NULL,
    menuId INT NOT NULL,
    name VARCHAR(100) NOT NULL,
    quantity INT NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (orderId) REFERENCES orders(orderId) ON DELETE CASCADE,
    FOREIGN KEY (menuId) REFERENCES menu(menuId)
);

-- 6. Create order_history table
CREATE TABLE order_history (
    orderHistoryId INT PRIMARY KEY AUTO_INCREMENT,
    orderId INT NOT NULL,
    userId INT NOT NULL,
    viewedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (orderId) REFERENCES orders(orderId) ON DELETE CASCADE,
    FOREIGN KEY (userId) REFERENCES user(userId) ON DELETE CASCADE
);
```

**Insert Sample Data:**

```sql
-- Insert sample users
INSERT INTO user (userName, email, password, phoneNumber, address, role) VALUES
('Demo User', 'demo@rcfoods.com', 'demo123', '9876543210', '123 Main Street, City', 'CUSTOMER'),
('Admin User', 'admin@rcfoods.com', 'admin123', '9876543211', 'Admin Address', 'ADMIN');

-- Insert sample restaurants
INSERT INTO restaurant (name, cuisineType, deliveryTime, ratings, imagePath, address) VALUES
('Taste of India', 'Indian', '30-40 mins', 4.5, 'RCFoodsImages/indian.jpg', 'MG Road, Bangalore'),
('Pizza Paradise', 'Italian', '25-35 mins', 4.2, 'RCFoodsImages/pizza.jpg', 'Indiranagar, Bangalore'),
('Chinese Dragon', 'Chinese', '35-45 mins', 4.7, 'RCFoodsImages/chinese.jpg', 'Koramangala, Bangalore'),
('Burger House', 'Fast Food', '20-30 mins', 4.0, 'RCFoodsImages/burger.jpg', 'Whitefield, Bangalore');

-- Insert sample menu items
INSERT INTO menu (restaurantId, name, description, price, ratings, imagePath, category) VALUES
-- Taste of India menu
(1, 'Butter Chicken', 'Creamy tomato-based chicken curry', 299.00, 4.8, 'RCFoodsImages/butter_chicken.jpg', 'Main Course'),
(1, 'Paneer Tikka', 'Grilled cottage cheese with spices', 249.00, 4.6, 'RCFoodsImages/paneer_tikka.jpg', 'Starter'),
(1, 'Garlic Naan', 'Soft bread with garlic', 49.00, 4.5, 'RCFoodsImages/naan.jpg', 'Bread'),
(1, 'Biryani', 'Aromatic rice with spices and chicken', 349.00, 4.9, 'RCFoodsImages/biryani.jpg', 'Main Course'),

-- Pizza Paradise menu
(2, 'Margherita Pizza', 'Classic cheese pizza', 349.00, 4.6, 'RCFoodsImages/margherita.jpg', 'Pizza'),
(2, 'Pepperoni Pizza', 'Pizza with pepperoni', 399.00, 4.7, 'RCFoodsImages/pepperoni.jpg', 'Pizza'),
(2, 'Garlic Bread', 'Toasted bread with garlic butter', 99.00, 4.4, 'RCFoodsImages/garlic_bread.jpg', 'Starter'),
(2, 'Pasta Alfredo', 'Creamy white sauce pasta', 299.00, 4.5, 'RCFoodsImages/pasta.jpg', 'Main Course'),

-- Chinese Dragon menu
(3, 'Hakka Noodles', 'Stir-fried noodles with vegetables', 199.00, 4.4, 'RCFoodsImages/noodles.jpg', 'Noodles'),
(3, 'Manchurian', 'Deep-fried vegetable balls in sauce', 249.00, 4.6, 'RCFoodsImages/manchurian.jpg', 'Starter'),
(3, 'Fried Rice', 'Fried rice with vegetables', 189.00, 4.3, 'RCFoodsImages/fried_rice.jpg', 'Rice'),
(3, 'Spring Rolls', 'Crispy vegetable rolls', 149.00, 4.5, 'RCFoodsImages/spring_rolls.jpg', 'Starter'),

-- Burger House menu
(4, 'Classic Burger', 'Beef burger with cheese', 199.00, 4.2, 'RCFoodsImages/burger.jpg', 'Burger'),
(4, 'Chicken Burger', 'Grilled chicken burger', 179.00, 4.3, 'RCFoodsImages/chicken_burger.jpg', 'Burger'),
(4, 'French Fries', 'Crispy potato fries', 99.00, 4.1, 'RCFoodsImages/fries.jpg', 'Sides'),
(4, 'Coke', 'Chilled soft drink', 49.00, 4.0, 'RCFoodsImages/coke.jpg', 'Beverage');
```

#### 3️⃣ Configure Database Connection

Update the credentials in `MyCredentials.java`:

```java
// src/main/java/com/rcfood/credentials/MyCredentials.java
package com.rcfood.credentials;

public class MyCredentials {
    public static final String DB_URL = "jdbc:mysql://localhost:3306/rcfoods";
    public static final String DB_USER = "root";
    public static final String DB_PASSWORD = "your_password";
    public static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
}
```

#### 4️⃣ Add MySQL Connector JAR

1. Download MySQL Connector/J from [MySQL official website](https://dev.mysql.com/downloads/connector/j/)
2. Add the JAR file to your project:
   - **Eclipse**: Right-click project → Build Path → Add External Archives
   - **IntelliJ**: File → Project Structure → Libraries → Add JAR
   - **Manual**: Copy JAR to `WEB-INF/lib/` folder

#### 5️⃣ Configure Apache Tomcat

**In Eclipse:**
1. Window → Preferences → Server → Runtime Environments
2. Add → Apache Tomcat v9.0
3. Browse to Tomcat installation directory
4. Apply and Close

**In IntelliJ IDEA:**
1. Run → Edit Configurations
2. Add New Configuration → Tomcat Server → Local
3. Configure Tomcat Home
4. Deploy the application

#### 6️⃣ Deploy and Run

**Using Eclipse:**
1. Right-click on project
2. Run As → Run on Server
3. Select Tomcat server
4. Application will open in browser

**Using IntelliJ:**
1. Click Run button
2. Application will deploy automatically

**Manual Deployment:**
1. Export project as WAR file
2. Copy WAR to Tomcat's `webapps` folder
3. Start Tomcat: `bin/startup.sh` (Linux/Mac) or `bin/startup.bat` (Windows)
4. Access at: `http://localhost:8080/RCFOODS`

#### 7️⃣ Access the Application

```
Home Page: http://localhost:8080/RCFOODS/
Login Page: http://localhost:8080/RCFOODS/SignIn.jsp
Register: http://localhost:8080/RCFOODS/SignUp.jsp
```

### Quick Start Commands

```bash
# Clone repository
git clone https://github.com/yourusername/rcfoods.git

# Navigate to project
cd rcfoods

# Create database
mysql -u root -p < database/schema.sql

# Insert sample data
mysql -u root -p < database/data.sql

# Build project (if using Maven)
mvn clean install

# Deploy to Tomcat
cp target/RCFOODS.war $TOMCAT_HOME/webapps/

# Start Tomcat
$TOMCAT_HOME/bin/startup.sh

# Access application
http://localhost:8080/RCFOODS
```

---

## ⚙️ Configuration

### web.xml Configuration

```xml
<?xml version="1.0" encoding="UTF-8"?>
<web-app xmlns="http://xmlns.jcp.org/xml/ns/javaee"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://xmlns.jcp.org/xml/ns/javaee
         http://xmlns.jcp.org/xml/ns/javaee/web-app_4_0.xsd"
         version="4.0">

    <display-name>RCFOODS</display-name>
    
    <!-- Welcome File List -->
    <welcome-file-list>
        <welcome-file>index.jsp</welcome-file>
    </welcome-file-list>
    
    <!-- Servlet Mappings -->
    <servlet>
        <servlet-name>SignInServlet</servlet-name>
        <servlet-class>com.rcfood.controller.SignInServlet</servlet-class>
    </servlet>
    <servlet-mapping>
        <servlet-name>SignInServlet</servlet-name>
        <url-pattern>/signin</url-pattern>
    </servlet-mapping>
    
    <servlet>
        <servlet-name>SignUpServlet</servlet-name>
        <servlet-class>com.rcfood.controller.SignUpServlet</servlet-class>
    </servlet>
    <servlet-mapping>
        <servlet-name>SignUpServlet</servlet-name>
        <url-pattern>/signup</url-pattern>
    </servlet-mapping>
    
    <servlet>
        <servlet-name>RestaurantServlet</servlet-name>
        <servlet-class>com.rcfood.controller.RestaurantServlet</servlet-class>
    </servlet>
    <servlet-mapping>
        <servlet-name>RestaurantServlet</servlet-name>
        <url-pattern>/restaurants</url-pattern>
    </servlet-mapping>
    
    <servlet>
        <servlet-name>MenuServlet</servlet-name>
        <servlet-class>com.rcfood.controller.MenuServlet</servlet-class>
    </servlet>
    <servlet-mapping>
        <servlet-name>MenuServlet</servlet-name>
        <url-pattern>/menu</url-pattern>
    </servlet-mapping>
    
    <servlet>
        <servlet-name>CartServlet</servlet-name>
        <servlet-class>com.rcfood.controller.CartServlet</servlet-class>
    </servlet>
    <servlet-mapping>
        <servlet-name>CartServlet</servlet-name>
        <url-pattern>/cart</url-pattern>
    </servlet-mapping>
    
    <servlet>
        <servlet-name>ConfirmOrderServlet</servlet-name>
        <servlet-class>com.rcfood.controller.ConfirmOrderServlet</servlet-class>
    </servlet>
    <servlet-mapping>
        <servlet-name>ConfirmOrderServlet</servlet-name>
        <url-pattern>/confirmorder</url-pattern>
    </servlet-mapping>
    
    <servlet>
        <servlet-name>OrderHistoryServlet</servlet-name>
        <servlet-class>com.rcfood.controller.OrderHistoryServlet</servlet-class>
    </servlet>
    <servlet-mapping>
        <servlet-name>OrderHistoryServlet</servlet-name>
        <url-pattern>/orderhistory</url-pattern>
    </servlet-mapping>
    
    <servlet>
        <servlet-name>LogoutServlet</servlet-name>
        <servlet-class>com.rcfood.controller.LogoutServlet</servlet-class>
    </servlet>
    <servlet-mapping>
        <servlet-name>LogoutServlet</servlet-name>
        <url-pattern>/logout</url-pattern>
    </servlet-mapping>
    
    <!-- Session Configuration -->
    <session-config>
        <session-timeout>30</session-timeout> <!-- 30 minutes -->
    </session-config>
    
    <!-- Error Pages -->
    <error-page>
        <error-code>404</error-code>
        <location>/error404.jsp</location>
    </error-page>
    
    <error-page>
        <error-code>500</error-code>
        <location>/error500.jsp</location>
    </error-page>
    
</web-app>
```

### Database Connection Configuration

```java
// MyCredentials.java
package com.rcfood.credentials;

public class MyCredentials {
    // Database Configuration
    public static final String DB_URL = "jdbc:mysql://localhost:3306/rcfoods";
    public static final String DB_USER = "root";
    public static final String DB_PASSWORD = "your_password";
    public static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    
    // Connection Pool Settings (Optional)
    public static final int MAX_CONNECTIONS = 10;
    public static final int CONNECTION_TIMEOUT = 30000; // 30 seconds
    
    // Application Settings
    public static final int SESSION_TIMEOUT = 1800; // 30 minutes in seconds
    public static final String IMAGE_UPLOAD_PATH = "RCFoodsImages/";
}
```

---

## 🔗 Servlet Mappings

### URL Patterns and Servlet Mappings

| URL Pattern | Servlet | Method | Description |
|-------------|---------|--------|-------------|
| `/signin` | SignInServlet | POST | User login |
| `/signup` | SignUpServlet | POST | User registration |
| `/logout` | LogoutServlet | GET | User logout |
| `/restaurants` | RestaurantServlet | GET | Display restaurants |
| `/menu` | MenuServlet | GET | Display restaurant menu |
| `/cart` | CartServlet | GET/POST | Cart operations |
| `/confirmorder` | ConfirmOrderServlet | POST | Place order |
| `/orderhistory` | OrderHistoryServlet | GET | View order history |

### Example Servlet Code

```java
// SignInServlet.java
@WebServlet("/signin")
public class SignInServlet extends HttpServlet {
    
    private UserDao userDao;
    
    @Override
    public void init() throws ServletException {
        userDao = new UserDaoImplementation();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        try {
            User user = userDao.validateUser(email, password);
            
            if (user != null) {
                // Create session
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                session.setMaxInactiveInterval(1800); // 30 minutes
                
                // Redirect to restaurants
                response.sendRedirect("restaurants");
            } else {
                // Invalid credentials
                request.setAttribute("error", "Invalid email or password");
                request.getRequestDispatcher("SignIn.jsp").forward(request, response);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred. Please try again.");
            request.getRequestDispatcher("SignIn.jsp").forward(request, response);
        }
    }
}
```

---

## 🔒 Security

### Security Features Implemented

#### 1️⃣ SQL Injection Prevention

Using **PreparedStatement** instead of Statement:

```java
// UserDaoImplementation.java
public User validateUser(String email, String password) {
    String query = "SELECT * FROM user WHERE email = ? AND password = ?";
    
    try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
         PreparedStatement pstmt = conn.prepareStatement(query)) {
        
        pstmt.setString(1, email);
        pstmt.setString(2, password);
        
        ResultSet rs = pstmt.executeQuery();
        
        if (rs.next()) {
            // User found - create User object
            return extractUserFromResultSet(rs);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    
    return null; // User not found
}
```

**Why PreparedStatement?**
- Prevents SQL injection attacks
- Automatically escapes special characters
- Improves performance (query pre-compilation)

#### 2️⃣ Session Management

```java
// Check if user is logged in
protected void doGet(HttpServletRequest request, HttpServletResponse response) {
    HttpSession session = request.getSession(false);
    
    if (session == null || session.getAttribute("user") == null) {
        // User not logged in - redirect to login
        response.sendRedirect("SignIn.jsp");
        return;
    }
    
    // User is logged in - proceed
    User user = (User) session.getAttribute("user");
    // ... rest of the code
}
```

#### 3️⃣ Password Hashing (Enhancement Needed)

**Current Implementation:**
```java
// Plain text password (NOT SECURE)
String password = request.getParameter("password");
```

**Recommended Enhancement:**
```java
import org.mindrot.jbcrypt.BCrypt;

// Hash password during registration
String password = request.getParameter("password");
String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

// Validate password during login
boolean passwordMatch = BCrypt.checkpw(inputPassword, hashedPassword);
```

#### 4️⃣ Input Validation

```java
// Validate email format
private boolean isValidEmail(String email) {
    String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
    Pattern pattern = Pattern.compile(emailRegex);
    return pattern.matcher(email).matches();
}

// Validate password strength
private boolean isStrongPassword(String password) {
    // At least 8 characters, 1 uppercase, 1 lowercase, 1 digit
    String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d]{8,}$";
    Pattern pattern = Pattern.compile(passwordRegex);
    return pattern.matcher(password).matches();
}
```

#### 5️⃣ XSS Prevention

```jsp
<!-- Use JSTL c:out to escape HTML -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!-- Instead of: -->
<%= userName %>

<!-- Use: -->
<c:out value="${userName}" />
```

#### 6️⃣ CSRF Protection (Enhancement)

```java
// Generate CSRF token
String csrfToken = UUID.randomUUID().toString();
session.setAttribute("csrfToken", csrfToken);

// Add to form
<input type="hidden" name="csrfToken" value="${csrfToken}">

// Validate on submission
String sessionToken = (String) session.getAttribute("csrfToken");
String requestToken = request.getParameter("csrfToken");

if (!sessionToken.equals(requestToken)) {
    throw new SecurityException("CSRF token mismatch");
}
```

### Security Best Practices

✅ Use PreparedStatement for all database queries  
✅ Hash passwords with BCrypt or similar  
✅ Validate all user inputs  
✅ Use HttpOnly and Secure flags for cookies  
✅ Implement HTTPS in production  
✅ Regular security audits  
✅ Keep dependencies updated  
✅ Implement proper error handling  
✅ Use parameterized queries  
✅ Sanitize user inputs  

---

## 📸 Screenshots

### 1. Home Page
```
┌────────────────────────────────────────────────────┐
│                    RCFOODS                          │
│          Your Favorite Food, Delivered Fast         │
│                                                     │
│     ┌────────────┐         ┌────────────┐         │
│     │   Login    │         │  Register  │         │
│     └────────────┘         └────────────┘         │
│                                                     │
│   Featured Restaurants                             │
│   ┌───────────┐  ┌───────────┐  ┌───────────┐    │
│   │ Indian    │  │ Italian   │  │ Chinese   │    │
│   │ Cuisine   │  │ Pizza     │  │ Noodles   │    │
│   └───────────┘  └───────────┘  └───────────┘    │
└────────────────────────────────────────────────────┘
```

### 2. Restaurant List Page
```
┌────────────────────────────────────────────────────┐
│  RCFOODS | Restaurants | Cart | Profile | Logout   │
├────────────────────────────────────────────────────┤
│                                                     │
│  🍽️ Taste of India                                │
│     ★★★★☆ 4.5  | 🕐 30-40 mins  | 🍛 Indian      │
│     [View Menu]                                     │
│                                                     │
│  🍕 Pizza Paradise                                 │
│     ★★★★☆ 4.2  | 🕐 25-35 mins  | 🍕 Italian     │
│     [View Menu]                                     │
│                                                     │
│  🥡 Chinese Dragon                                 │
│     ★★★★★ 4.7  | 🕐 35-45 mins  | 🥢 Chinese     │
│     [View Menu]                                     │
└────────────────────────────────────────────────────┘
```

### 3. Menu Page
```
┌────────────────────────────────────────────────────┐
│  Taste of India - Menu                              │
├────────────────────────────────────────────────────┤
│                                                     │
│  Butter Chicken                          ₹299      │
│  Creamy tomato-based chicken curry                  │
│  ★★★★☆ 4.8                                        │
│  Qty: [1] ▼  [Add to Cart]                        │
│  ─────────────────────────────────────────────     │
│  Paneer Tikka                            ₹249      │
│  Grilled cottage cheese with spices                 │
│  ★★★★☆ 4.6                                        │
│  Qty: [1] ▼  [Add to Cart]                        │
│  ─────────────────────────────────────────────     │
│  Garlic Naan                              ₹49       │
│  Soft bread with garlic                             │
│  ★★★★☆ 4.5                                        │
│  Qty: [1] ▼  [Add to Cart]                        │
└────────────────────────────────────────────────────┘
```

### 4. Shopping Cart
```
┌────────────────────────────────────────────────────┐
│  Your Cart (3 items)                                │
├────────────────────────────────────────────────────┤
│                                                     │
│  Butter Chicken                                     │
│  Qty: [ - ] 2 [ + ]                     ₹598      │
│  [Remove]                                           │
│  ─────────────────────────────────────────────     │
│  Paneer Tikka                                       │
│  Qty: [ - ] 1 [ + ]                     ₹249      │
│  [Remove]                                           │
│  ─────────────────────────────────────────────     │
│  Garlic Naan                                        │
│  Qty: [ - ] 2 [ + ]                      ₹98      │
│  [Remove]                                           │
│  ─────────────────────────────────────────────     │
│                                                     │
│  Subtotal:                              ₹945      │
│  Taxes (5%):                             ₹47       │
│  Delivery:                               ₹40       │
│  ─────────────────────────────────────────────     │
│  Total:                                ₹1032      │
│                                                     │
│          [Proceed to Checkout]                      │
└────────────────────────────────────────────────────┘
```

### 5. Order Confirmation
```
┌────────────────────────────────────────────────────┐
│           ✅ Order Placed Successfully!            │
├────────────────────────────────────────────────────┤
│                                                     │
│  Order ID: #12345                                   │
│  Date: December 29, 2024, 3:45 PM                   │
│                                                     │
│  Order Details:                                     │
│  • Butter Chicken x 2                               │
│  • Paneer Tikka x 1                                 │
│  • Garlic Naan x 2                                  │
│                                                     │
│  Total Amount: ₹1032                               │
│  Payment Mode: Cash on Delivery                     │
│                                                     │
│  Estimated Delivery: 30-40 minutes                  │
│                                                     │
│  [View Order History]  [Continue Shopping]          │
└────────────────────────────────────────────────────┘
```

### 6. Order History
```
┌────────────────────────────────────────────────────┐
│  Your Orders                                        │
├────────────────────────────────────────────────────┤
│                                                     │
│  Order #12345 - December 29, 2024                   │
│  Restaurant: Taste of India                         │
│  Status: Delivered ✅                               │
│  Total: ₹1032                                      │
│  Payment: Cash on Delivery                          │
│  [View Details] [Reorder]                           │
│  ─────────────────────────────────────────────     │
│  Order #12344 - December 28, 2024                   │
│  Restaurant: Pizza Paradise                         │
│  Status: Cancelled ❌                               │
│  Total: ₹748                                       │
│  Payment: Online Payment                            │
│  [View Details]                                     │
│  ─────────────────────────────────────────────     │
│  Order #12343 - December 27, 2024                   │
│  Restaurant: Chinese Dragon                         │
│  Status: Delivered ✅                               │
│  Total: ₹596                                       │
│  Payment: Card Payment                              │
│  [View Details] [Reorder]                           │
└────────────────────────────────────────────────────┘
```

---

## 🎓 Learning Outcomes

### Technical Skills Gained

#### 1️⃣ **MVC Architecture**
- ✅ Understanding separation of concerns
- ✅ Model-View-Controller pattern implementation
- ✅ Layer-wise application design
- ✅ Loose coupling between components

#### 2️⃣ **Java Web Development**
- ✅ Servlet lifecycle (init, service, destroy)
- ✅ Request-response handling
- ✅ HTTP methods (GET, POST)
- ✅ Session management
- ✅ Cookie handling
- ✅ Request dispatching and redirection

#### 3️⃣ **Database Operations**
- ✅ JDBC connectivity
- ✅ PreparedStatement for SQL injection prevention
- ✅ CRUD operations
- ✅ Database transactions
- ✅ Foreign key relationships
- ✅ Complex queries with JOIN operations

#### 4️⃣ **DAO Pattern**
- ✅ Data Access Object design pattern
- ✅ Interface-based programming
- ✅ Abstraction of database operations
- ✅ Easy testing and mocking

#### 5️⃣ **Session Management**
- ✅ HttpSession creation and management
- ✅ Session attribute storage
- ✅ Session timeout configuration
- ✅ Session invalidation

#### 6️⃣ **Application Flow**
- ✅ User authentication flow
- ✅ Shopping cart implementation
- ✅ Order processing workflow
- ✅ Order history tracking

#### 7️⃣ **Security Concepts**
- ✅ SQL injection prevention
- ✅ Input validation
- ✅ Session security
- ✅ Password handling

#### 8️⃣ **Frontend Integration**
- ✅ JSP (JavaServer Pages)
- ✅ Dynamic content rendering
- ✅ Form handling
- ✅ Data display from backend

### Soft Skills Developed

- ✅ **Problem-solving**: Breaking down complex workflows
- ✅ **Project planning**: Organizing code structure
- ✅ **Documentation**: Writing clear READMEs
- ✅ **Version control**: Using Git for code management
- ✅ **Debugging**: Identifying and fixing issues

### Real-World Applications

This project demonstrates skills applicable to:
- 🌐 E-commerce platforms
- 🍔 Food delivery apps
- 🛒 Shopping cart systems
- 📦 Order management systems
- 👤 User authentication systems

---

## 🚀 Future Enhancements

### Planned Features

#### 1️⃣ **Spring Boot Migration**
- Migrate from plain Servlets to Spring Boot
- Use Spring MVC for controllers
- Spring Data JPA for database operations
- Spring Security for authentication

#### 2️⃣ **Enhanced Security**
```java
// JWT-based authentication
@PostMapping("/login")
public ResponseEntity<?> login(@RequestBody LoginRequest request) {
    String token = jwtService.generateToken(user);
    return ResponseEntity.ok(new JwtResponse(token));
}
```

#### 3️⃣ **Payment Gateway Integration**
- Razorpay integration
- Stripe payment processing
- Secure payment handling
- Payment confirmation emails

#### 4️⃣ **Admin Dashboard**
```
Features:
- View all orders
- Manage restaurants
- Add/edit menu items
- View analytics
- User management
```

#### 5️⃣ **Real-time Features**
```javascript
// WebSocket for order tracking
const socket = new WebSocket('ws://localhost:8080/track-order');
socket.onmessage = (event) => {
    updateOrderStatus(JSON.parse(event.data));
};
```

#### 6️⃣ **Search & Filters**
- Restaurant search
- Cuisine filter
- Price range filter
- Rating filter
- Sort options

#### 7️⃣ **Reviews & Ratings**
```sql
CREATE TABLE reviews (
    reviewId INT PRIMARY KEY AUTO_INCREMENT,
    userId INT,
    restaurantId INT,
    menuId INT,
    rating INT,
    comment TEXT,
    createdAt TIMESTAMP,
    FOREIGN KEY (userId) REFERENCES user(userId),
    FOREIGN KEY (restaurantId) REFERENCES restaurant(restaurantId),
    FOREIGN KEY (menuId) REFERENCES menu(menuId)
);
```

#### 8️⃣ **Notifications**
- Order confirmation SMS
- Email notifications
- Push notifications
- Order status updates

#### 9️⃣ **REST API Version**
```java
@RestController
@RequestMapping("/api/v1")
public class RestaurantController {
    
    @GetMapping("/restaurants")
    public ResponseEntity<List<Restaurant>> getAllRestaurants() {
        return ResponseEntity.ok(restaurantService.getAllRestaurants());
    }
    
    @GetMapping("/restaurants/{id}/menu")
    public ResponseEntity<List<Menu>> getMenu(@PathVariable Long id) {
        return ResponseEntity.ok(menuService.getMenuByRestaurant(id));
    }
}
```

#### 🔟 **Mobile Application**
- React Native app
- Flutter app
- API integration
- Push notifications

### Additional Improvements

- ✅ Password hashing with BCrypt
- ✅ Email verification
- ✅ Forgot password functionality
- ✅ Profile picture upload
- ✅ Order tracking with map
- ✅ Loyalty points system
- ✅ Coupon codes and discounts
- ✅ Multiple delivery addresses
- ✅ Scheduled orders
- ✅ Restaurant analytics dashboard

---

## 🤝 Contributing

We welcome contributions! Here's how you can help:

### How to Contribute

1. **Fork the repository**
```bash
git clone https://github.com/mudasalasaibabu/rcfoods.git
```

2. **Create a feature branch**
```bash
git checkout -b feature/your-feature-name
```

3. **Make your changes**
```bash
# Write code
# Add tests
# Update documentation
```

4. **Commit your changes**
```bash
git commit -m "Add: feature description"
```

5. **Push to your fork**
```bash
git push origin feature/your-feature-name
```

6. **Create Pull Request**
- Go to the original repository
- Click "New Pull Request"
- Describe your changes
- Submit for review

### Contribution Guidelines

- Follow existing code style
- Write meaningful commit messages
- Update documentation for new features
- Add comments for complex logic
- Test your changes thoroughly

### Areas for Contribution

- 🐛 Bug fixes
- ✨ New features
- 📚 Documentation improvements
- 🎨 UI/UX enhancements
- ⚡ Performance optimizations
- 🔒 Security improvements
- ✅ Test coverage

---

## 👨‍💻 Author

**Mudasala Saibabu**  
Java Backend Developer

### 📫 Connect with Me

[![GitHub](https://img.shields.io/badge/GitHub-mudasalasaibabu-181717?style=for-the-badge&logo=github)](https://github.com/mudasalasaibabu)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-mudasala--saibabu-0077B5?style=for-the-badge&logo=linkedin)](https://www.linkedin.com/in/mudasala-saibabu)
[![Email](https://img.shields.io/badge/Email-contact-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:mudasalasaibabu@gmail.com)

### 💼 Portfolio
- 🌐 [Portfolio Website](https://yourportfolio.com)
- 📝 [Technical Blog](https://yourblog.com)
- 💻 [More Projects](https://github.com/mudasalasaibabu)

### 🛠️ Skills

**Backend:**
![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat&logo=spring-boot&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=flat&logo=hibernate&logoColor=white)

**Database:**
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat&logo=mysql&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=flat&logo=postgresql&logoColor=white)

**Frontend:**
![HTML5](https://img.shields.io/badge/HTML5-E34F26?style=flat&logo=html5&logoColor=white)
![CSS3](https://img.shields.io/badge/CSS3-1572B6?style=flat&logo=css3&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=flat&logo=javascript&logoColor=black)

**Tools:**
![Git](https://img.shields.io/badge/Git-F05032?style=flat&logo=git&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat&logo=apache-maven&logoColor=white)
![Tomcat](https://img.shields.io/badge/Tomcat-F8DC75?style=flat&logo=apache-tomcat&logoColor=black)

---

## 📝 License

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

```
MIT License

Copyright (c) 2024 Mudasala Saibabu

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

## 🙏 Acknowledgments

- **Apache Tomcat Team** - Servlet container
- **MySQL Community** - Database platform
- **Oracle** - Java platform
- **Stack Overflow Community** - Problem-solving help
- **My Mentors & Teachers** - Guidance and support
- **Open Source Community** - Inspiration and learning

---

## 📖 Interview Preparation

### Quick Project Summary

> "RCFOODS is a Java-based online food ordering system built using **MVC architecture**. It allows users to browse restaurants, manage a cart, place orders, and view order history. I used **Servlets** for controllers, **JSP** for views, **JDBC** for database operations, **MySQL** for data persistence, and **HttpSession** for cart and user management. The cart uses a `Map<Integer, CartItems>` structure to prevent duplicates and enable efficient operations. Key features include secure authentication, session management, PreparedStatement for SQL injection prevention, and a complete order lifecycle from browsing to history tracking."

### Common Interview Questions

**Q1: Why did you use MVC architecture?**
> "MVC provides clean separation of concerns - Model handles business logic and data, View handles presentation, and Controller manages request flow. This makes the code modular, testable, and maintainable."

**Q2: Why Map for the cart instead of List?**
> "Map provides O(1) lookup time, prevents duplicate entries using menuId as key, and makes quantity updates efficient. A List would require iteration to find items."

**Q3: How did you handle SQL injection?**
> "I used PreparedStatement instead of Statement. PreparedStatement automatically escapes special characters and prevents SQL injection by separating query structure from data."

**Q4: Explain your order placement flow.**
> "When user clicks 'Place Order': 1) Validate session and cart, 2) Calculate total, 3) Begin transaction, 4) Insert into orders table, 5) Insert items into order_items, 6) Create order history entry, 7) Commit transaction, 8) Clear cart, 9) Show confirmation."

**Q5: How is session management implemented?**
> "I use HttpSession to store user and cart objects. Session is created on login with 30-minute timeout. Each request validates session before accessing protected resources. Session is invalidated on logout."

---

## 🎯 Project Statistics

```
📊 Project Metrics:
───────────────────
Lines of Code:     ~5,000+
Java Classes:      25+
JSP Pages:         12
Servlets:          8
Database Tables:   6
Total Features:    20+
Development Time:  4 weeks
```

---

## 🔮 Version History

### Version 1.0.0 (Current)
- ✅ User authentication
- ✅ Restaurant browsing
- ✅ Menu viewing
- ✅ Shopping cart
- ✅ Order placement
- ✅ Order history
- ✅ Session management
- ✅ DAO pattern implementation

### Planned Version 1.1.0
- 🔄 Password hashing
- 🔄 Email notifications
- 🔄 Search functionality
- 🔄 Rating system

### Planned Version 2.0.0
- 🔄 Spring Boot migration
- 🔄 REST API
- 🔄 JWT authentication
- 🔄 Payment gateway

---

<div align="center">

### ⭐ Star this repository if you find it helpful!

**Made with ❤️ using Java, Servlets, JSP, and MySQL**

---

**© 2024 Mudasala Saibabu. All Rights Reserved.**

[⬆ Back to Top](#-rcfoods---online-food-ordering-system)

</div>