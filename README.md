# Ecommerce API

Simple Spring Boot ecommerce backend with:
- JWT login
- public product listing and search
- consumer cart management
- seller product CRUD

## Run

```bash
cd Ecommerce
./mvnw.cmd spring-boot:run
```

## Default URL

`http://localhost:8080`

## Key endpoints

- `POST /api/public/login` - authenticate and get JWT
- `GET /api/public/product` - list all products
- `GET /api/public/product/search?keyword=...` - search products

Protected consumer routes (JWT + CONSUMER role):
- `GET /api/auth/consumer/cart`
- `POST /api/auth/consumer/cart`
- `PUT /api/auth/consumer/cart`
- `DELETE /api/auth/consumer/cart`

Protected seller routes (JWT + SELLER role):
- `POST /api/auth/seller/product`
- `GET /api/auth/seller/product`
- `GET /api/auth/seller/product/{productId}`
- `PUT /api/auth/seller/product`
- `DELETE /api/auth/seller/product/{productId}`

## H2 Console

`http://localhost:8080/h2-console`

JDBC URL: `jdbc:h2:mem:testdb`
User: `sa`
Password: `pass`
