# Record Shop – E-Commerce API

A Spring Boot REST API for an online store. I took an existing (Version 1) application, fixed bugs in it and added new features to the backend. A provided frontend website uses the API.

## Features

- User registration and login with JWT authentication
- Browse, search and filter products
- Category management (create, update and delete are admin only)
- View and update your user profile
- Shopping cart that is saved between logins

## Tech Stack

Java, Spring Boot, Spring Data JPA, Spring Security, MySQL, JUnit 5, Insomnia

## Getting Started

1. Run `[create_database_record.sql` from the `database` folder in MySQL Workbench.
2. Check the database username and password in the application settings.
3. Run the Spring Boot application. The API starts at `http://localhost:8080`.
4. Open the frontend website project.

## API Endpoints

| Method | URL | Description |
|---|---|---|
| POST | `/register` | Create an account |
| POST | `/login` | Log in and get a token |
| GET | `/products` | List or search products (`cat`, `minPrice`, `maxPrice`, `subCategory`) |
| GET | `/products/{id}` | Get one product |
| POST | `/products` | Add a product (admin) |
| PUT | `/products/{id}` | Update a product (admin) |
| DELETE | `/products/{id}` | Delete a product (admin) |
| GET | `/categories` | List categories |
| GET | `/categories/{id}` | Get one category |
| GET | `/categories/{id}/products` | List products in a category |
| POST | `/categories` | Add a category (admin) |
| PUT | `/categories/{id}` | Update a category (admin) |
| DELETE | `/categories/{id}` | Delete a category (admin) |
| GET | `/profile` | View your profile (logged in) |
| PUT | `/profile` | Update your profile (logged in) |
| GET | `/cart` | View your cart (logged in) |
| POST | `/cart/products/{productId}` | Add a product to your cart (logged in) |
| PUT | `/cart/products/{productId}` | Change a quantity (logged in) |
| DELETE | `/cart` | Clear your cart (logged in) |

## Bugs Fixed

- **Product search:** some products were missing from search results.
- **Product update:** changes to stock were not being saved.

## Screenshots
### Home Page
<img width="720" height="450" alt="Record_Store_Home_Page" src="https://github.com/user-attachments/assets/9384605d-a35a-4f90-9df1-b07c7cc7a3fd" />

### Shopping Cart
<img width="720" height="450" alt="Record_Store_Cart" src="https://github.com/user-attachments/assets/c5b9ba4d-c311-4145-9233-12b401903668" />


### Profile
<img width="720" height="450" alt="Record_Store_Profile" src="https://github.com/user-attachments/assets/8b39375a-c75e-40ce-ba9e-4034a0fc2624" />



## Future Features

1. Checkout that turns the cart into an order
2. Order history
3. Remove a single item from the cart
4. Wishlist
5. Product reviews
