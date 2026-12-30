# 🛒 ShopDesk – E-Commerce Web Application

**ShopDesk** is a full-stack e-commerce web application developed using React and Spring Boot. It provides an online shopping experience where users can browse products, search and filter categories, manage their shopping cart, enter delivery details, and complete the checkout process.

The application also includes a basic admin interface for product management.

## 🚀 Features

- **Product Listing:** Display available products.
- **Product Search:** Search products by name, brand, and category.
- **Category Filtering:** Filter products by category.
- **Product Details:** View individual product information and stock availability.
- **Shopping Cart:** Add, update, and remove products.
- **Delivery Address:** Collect and validate customer delivery information.
- **Checkout:** Proceed with direct purchase or cart checkout.
- **Order Confirmation:** Display order confirmation after successful checkout.
- **Admin Panel:** Demo admin login and product creation functionality.
- **Image Support:** Display product images using Base64 data.

## 🛠️ Technology Stack

### Frontend
- React 18
- Vite 6
- React Router DOM 7
- JavaScript (ES6+)
- HTML5
- CSS3
- Fetch API

### Backend
- Java 17
- Spring Boot 3.2
- Spring Web
- Maven
- REST APIs

## 🏗️ Project Architecture

```text
                ShopDesk
                   |
          React Frontend (Vite)
                   |
          React Router & UI
                   |
          -------------------
          |                 |
    Ecommerce API       Address API
    Port: 8082          Port: 8083
          |                 |
    Products             Addresses
    Categories           Save Address
    Shopping Cart        Get Addresses
    Checkout
    Buy Operations
```

## 📂 Project Structure

```text
ShopDesk/
│
├── src/
│   ├── components/
│   ├── pages/
│   ├── App.jsx
│   ├── main.jsx
│   └── styles.css
│
├── backend/
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/shopdesk/address/
│           │       ├── AddressBackendApplication.java
│           │       ├── AddressController.java
│           │       └── AddressRequest.java
│           └── resources/
│               └── application.properties
│
├── package.json
└── README.md
```

## 🔗 Application Routes

| Route | Description |
|---|---|
| `/` | Product listing |
| `/product/:id` | Product details |
| `/cart` | Shopping cart |
| `/address/:id` | Delivery address |
| `/payment/:id` | Checkout and confirmation |
| `/admin` | Admin login |
| `/admin-panel` | Add new products |

## 🔌 API Endpoints

### Ecommerce Backend – Port 8082

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/product` | Get all products |
| GET | `/api/product/{id}` | Get product by ID |
| GET | `/api/categories` | Get categories |
| GET | `/api/cart` | Get shopping cart |
| POST | `/api/cart/items/{productId}?quantity=1` | Add cart item |
| PUT | `/api/cart/items/{productId}?quantity={quantity}` | Update quantity |
| DELETE | `/api/cart/items/{productId}` | Remove cart item |
| POST | `/api/cart/checkout` | Checkout cart |
| POST | `/api/product/{id}/buy?quantity={quantity}` | Buy product |
| POST | `/api` | Create product |

### Address Backend – Port 8083

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/addresses` | Save delivery address |
| GET | `/api/addresses` | Retrieve addresses |

## ⚙️ Installation & Setup

### Prerequisites

- Java 17
- Node.js and npm
- Maven
- IDE (IntelliJ IDEA / VS Code)
- Web browser

### 1. Clone the Repository

```bash
git clone <your-repository-url>
cd ShopDesk
```

### 2. Install Frontend Dependencies

```bash
npm install
```

### 3. Start Ecommerce Backend

Start the separate Spring Boot ecommerce backend on port `8082`.

### 4. Start Address Backend

Open a terminal:

```bash
cd backend
mvn spring-boot:run
```

Address backend runs at:

`http://localhost:8083`

### 5. Start React Frontend

Open another terminal in the frontend project directory:

```bash
npm run dev
```

Open the Vite URL:

`http://localhost:5173`

### 6. Build for Production

```bash
npm run build
```

The production-ready files will be generated inside the `dist` folder.

## 🔐 Admin Functionality

ShopDesk provides a basic admin interface:

- Admin login page.
- Product creation form.
- Product information submission.
- Optional product image upload.

**Note:** Admin authentication is currently a frontend demonstration using sessionStorage. It is not secure backend authentication.

## ⚠️ Current Limitations

- Admin login is not connected to backend authentication.
- Payment functionality is a UI demonstration, not a real payment gateway.
- Address data is stored in an in-memory Java ArrayList.
- Ecommerce backend source code is maintained separately and is not included in this repository.
- API URLs are currently hard-coded.
- Automated test cases are not yet implemented.

## 🔮 Future Improvements

- Implement Spring Security or JWT authentication.
- Integrate a secure payment gateway.
- Store addresses and orders in a relational database.
- Add product update and delete functionality.
- Improve API error handling.
- Add automated frontend and backend testing.
- Implement environment-based API configuration.
- Add pagination and caching.
- Deploy using Docker and CI/CD.

## 🎯 Project Objective

The main objective of ShopDesk is to develop a practical full-stack e-commerce application that demonstrates frontend development, REST API integration, backend communication, React state management, routing, and Java Spring Boot development.

## 👨‍💻 Developer

**Project Name:** ShopDesk – E-Commerce Web Application

**Project Type:** Full-Stack Web Development

**Frontend:** React.js

**Backend:** Java & Spring Boot

**Build Tool:** Maven & Vite

---

⭐ If you find this project useful, consider giving it a star!
