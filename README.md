# Food Ordering System — React + Spring Boot + MySQL

A full-stack starter project with a customer storefront, cart, checkout, order history, and an admin dashboard.

## Technology
- Frontend: React, Vite, React Router
- Backend: Java 17+, Spring Boot 3, Spring Data JPA, Spring Security, JWT
- Database: MySQL 8+

## Features
### Customer
- Register and log in
- Browse/search food menu
- Add/remove items and change quantities in cart
- Checkout with delivery address
- View order history and order status

### Admin
- Admin login
- Add, edit, and delete food items
- View all orders and update order status

### Included
- MySQL schema and sample data (`database/food_ordering.sql`)
- Backend seed data on first run (sample menu and demo admin)
- Step-by-step setup below

## Requirements
- Java 17 or newer
- Node.js 18 or newer and npm
- MySQL 8+
- VS Code or IntelliJ IDEA (optional)

## 1. Create the database
Start MySQL and run the SQL file:

```bash
mysql -u root -p < database/food_ordering.sql
```

The script creates a database named `food_ordering`. It also inserts sample food records. The Spring Boot application can also seed sample food if the menu is empty.

## 2. Configure the backend
Open `backend/src/main/resources/application.properties` and set your MySQL username/password:

```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

For local development, the default database URL is:
`jdbc:mysql://localhost:3306/food_ordering`

## 3. Start the backend
Open a terminal in the `backend` folder:

```bash
mvn spring-boot:run
```

Backend URL: `http://localhost:8080`

On first start, the app creates the tables and inserts sample menu data plus a demo administrator if they do not already exist.

**Demo admin**
- Email: `admin@foodie.com`
- Password: `Admin@123`

Change the demo password before using this project outside local development.

## 4. Start the React frontend
Open another terminal in the `frontend` folder:

```bash
npm install
npm run dev
```

Open the URL printed by Vite (normally `http://localhost:5173`).

## 5. Test the customer flow
1. Register a customer account.
2. Log in.
3. Add menu items to the cart.
4. Open Cart and place an order with a delivery address.
5. Open My Orders to view its status.

## 6. Test the admin flow
1. Log out.
2. Log in using the demo admin credentials above.
3. Open Admin.
4. Add/edit/delete food items.
5. Update an order status.

## API overview
| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/foods` | Public |
| GET | `/api/foods/{id}` | Public |
| POST | `/api/admin/foods` | Admin |
| PUT | `/api/admin/foods/{id}` | Admin |
| DELETE | `/api/admin/foods/{id}` | Admin |
| POST | `/api/orders` | Customer |
| GET | `/api/orders/my` | Customer |
| GET | `/api/admin/orders` | Admin |
| PATCH | `/api/admin/orders/{id}/status` | Admin |

## Notes / limitations
- Checkout records a Cash on Delivery order; no real payment gateway is connected.
- Food images use remote Unsplash URLs and require internet access to display. Replace them with your own images if preferred.
- JWT is stored in browser localStorage for this learning project. For production, consider secure HttpOnly cookies, stricter validation, rate limiting, HTTPS, and secret management.
- The SQL file is for a fresh local database. `spring.jpa.hibernate.ddl-auto=update` is enabled for convenient development.
