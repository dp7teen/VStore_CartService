# 🛒 VStore - Cart Service

This is the **Cart Service** for the VStore microservices-based e-commerce platform. It is responsible for managing a user's shopping cart, including adding, updating, and removing items.

This service communicates with the **Product Service** to verify product availability. It registers itself with the **Eureka Server** and is a core part of the [VStore project](https://github.com/your-username/VStore).

---

## ⚙️ Core Technologies

* **Backend**: Java 17, Spring Boot
* **Database**: MySQL
* **Security**: Spring Security, JWT
* **Service Discovery**: Spring Cloud Eureka Client

---

## 🔑 Environment Variables

* **`PORT`**: `9092`
* **`EUREKA_SERVER`**: URL of the Eureka registry.
* **`DB_URL`**: MySQL connection URL.
* **`DB_USERNAME`**: Database username.
* **`DB_PASSWORD`**: Database password.
* **`JWT_SECRET`**: Secret key for validating JWT tokens.

---

## 🚀 API Endpoints

* **GET `/api/cart`**: Retrieves the user's current cart. (Access: Authenticated)
* **POST `/api/cart`**: Adds a product to the cart (requires `productid` & `quantity` as params). (Access: Authenticated)
* **PUT `/api/cart`**: Updates a product's quantity in the cart (requires `productid` & `quantity` as params). (Access: Authenticated)
* **DELETE `/api/cart`**: Removes a product from the cart (requires `productid` as a param). (Access: Authenticated)

---

## ▶️ How to Run

1.  Ensure **MySQL** and the **VStore-EurekaServer** are running. The **Product Service** should also be running for full functionality.
2.  Navigate to the `VStore-CartService/` directory.
3.  Run the service using Maven:
    ```bash
    mvn spring-boot:run
    ```
4.  The service will register with Eureka and be available on port `9092`.
