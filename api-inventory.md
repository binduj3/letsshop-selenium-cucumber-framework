# API Inventory – Let's Shop

**Base URL:** `https://rahulshettyacademy.com`

## Flow of values between calls

```
login ──► token  ──► Authorization header on every other call
      └─► userId ──► add-to-cart, cart count/products, orders for customer
get-all-products ──► productId (+ full product object) ──► add-to-cart, product detail, create-order
create-order ──► orderId(s) ──► orders for customer, order details, delete-order
```

---

## 1. Login

- **POST** `/api/ecom/auth/login`
- **Headers:** `Content-Type: application/json`
- **Request:**
  ```json
  { "userEmail": "<email>", "userPassword": "<password>" }
  ```
- **Response (200):**
  ```json
  { "token": "<token>", "userId": "<userId>", "message": "Login Successfully" }
  ```
- **Used later:** `token` → `Authorization` header; `userId` → cart and order calls
- **Negative (UI LOG-03):** wrong credentials → error response with message `Incorrect email or password.` *(check
  status code in DevTools)*

## 2. Get all products *(add – loads the dashboard)*

- **POST** `/api/ecom/product/get-all-products`
- **Headers:** `Authorization: <token>`, `Content-Type: application/json`
- **Request (no filters):**
`{
"productName": "",
"minPrice": null,
"maxPrice": null,
"productCategory": [],
"productSubCategory": [],
"productFor": []
}`
  ```
- **Response (200):** `{ "data":
[ {   "_id": "6960eac0c941646b7a8b3e68",
  "productName": "ADIDAS ORIGINAL",
  "productCategory": "electronics",
  "productSubCategory": "mobiles",
  "productPrice": 11500,
  "productDescription": "Apple phone",
  "productImage": "<image-url>",
  "productRating": "0",
  "productTotalOrders": "0",
  "productStatus": true,
  "productFor": "women",
  "productAddedBy": "admin",
  "__v": 0}],
  "count": 3,
  "message": "All Products fetched Successfully"
  }`
- **Used later:** `_id` = `<productId>`; the whole product object is sent in add-to-cart
- **Note:** this is also the call behind the search and price filter (DAS-04, DAS-05)

## 3. Add to cart

- **POST** `/api/ecom/user/add-to-cart`
- **Headers:** `Authorization: <token>`, `Content-Type: application/json`
- **Request:** the product is a **nested object**, including its own `_id`:
  ```json
  {
    "_id": "<userId>",
    "product": {
      "_id": "<productId>",
      "productName": "ADIDAS ORIGINAL",
      "productCategory": "electronics",
      "productSubCategory": "mobiles",
      "productPrice": 11500,
      "productDescription": "Apple phone",
      "productImage": "<imageUrl>",
      "productRating": "0",
      "productTotalOrders": "0",
      "productStatus": true,
      "productFor": "women",
      "productAddedBy": "admin",
      "__v": 0
    }
  }
  ```

- **Response (200):** `{ "message": "Product Added To Cart" }`
- **Depends on:** login (`token`, `userId`), get-all-products (product object)

## 4. Get cart count

- **GET** `/api/ecom/user/get-cart-count/<userId>`
- **Headers:** `Authorization: <token>`
- **Response (200):** `{ "count": 1, "message": "Cart Data Found" }`
- **Depends on:** login (`token`, `userId`)
- **Use:** API check for the cart badge (DAS-02, DAS-06)

## 5. Get cart products

- **GET** `/api/ecom/user/get-cart-products/<userId>`
- **Headers:** `Authorization: <token>`
- **Response (200):**
  `{ "products": [ { "_id": "<productId>", "productName": "ADIDAS ORIGINAL", "productPrice": 11500, ... } ], "count": 1, "message": "Cart Data Found" }`
- **Depends on:** login (`token`, `userId`)
- **Note:** DevTools may show **304 Not Modified** – that is the **browser cache**, not the API. The API itself returns
  **200**.
- **Note:** `_id` here is the **product's** id (`<productId>`), not an order id.

## 6. Remove from cart *(add – verify in DevTools by removing an item on the cart page)*

- **DELETE** `/api/ecom/user/remove-from-cart/<userId>/<productId>`
- **Headers:** `Authorization: <token>`
- **Response (200):** *(capture message)*
- **Use:** API cleanup of leftover cart items before a test (the Day 9 badge problem)

## 7. Get product detail

- **GET** `/api/ecom/product/get-product-detail/<productId>`
- **Headers:** `Authorization: <token>`
- **Response (200):**
  `{ "data": { "_id": "<productId>", "productName": "ADIDAS ORIGINAL", ... }, "message": "Product Details fetched Successfully" }`
- **Depends on:** login (`token`), get-all-products (`productId`)

## 8. Create order

- **POST** `/api/ecom/order/create-order`
- **Headers:** `Authorization: <token>`, `Content-Type: application/json`
- **Request:** one entry per product
  ```json
  { "orders": [ { "country": "India", "productOrderedId": "<productId>" } ] }
  ```
- **Response (201):**
  ```json
  { "orders": [ "<orderId>" ], "productOrderId": [ "<productId>" ], "message": "Order Placed Successfully" }
  ```
- **Depends on:** login (`token`), get-all-products (`productId`)
- **Used later:** `orders[]` = `<orderId>` list → order history, delete
- **Note:** `productOrderedId` in the request is the **product id** (the name is misleading)

## 9. Get orders for customer

- **GET** `/api/ecom/order/get-orders-for-customer/<userId>`
- **Headers:** `Authorization: <token>`
- **Response (200):**
  ```json
  {
    "data": [
      { "_id": "<orderId>", "orderById": "<userId>", "orderBy": "<email>",
        "productOrderedId": "<date text, e.g. Sun Dec 06>", "productName": "ADIDAS ORIGINAL",
        "country": "India", "orderPrice": "11500", ... }
    ],
    "count": <n>,
    "message": "Orders fetched for customer Successfully"
  }
  ```
- **Depends on:** login (`token`, `userId`)
- **Notes:** `orderPrice` is a **string** here (number in the product APIs). `productOrderedId` holds a **date text**,
  not an id – an API quirk worth noting.
- **Security (HIST-05):** call this with **user B's token** and **user A's userId** – it must not return A's orders

## 10. Get order details *(add – verify by clicking "View" in Order History)*

- **GET** `/api/ecom/order/get-orders-details?id=<orderId>`
- **Headers:** `Authorization: <token>`
- **Response (200):**
  `{ "data": { "_id": "<orderId>", "productName": "...", "orderPrice": "...", ... }, "message": "..." }`
- **Use:** HIST-02 (view order details)

## 11. Delete order

- **DELETE** `/api/ecom/order/delete-order/<orderId>`
- **Headers:** `Authorization: <token>`
- **Response (200):** `{ "message": "Orders Deleted Successfully" }`
- **Depends on:** login (`token`), create-order (`orderId`)
- **Use:** API cleanup after order scenarios (Day 15)

---

## Which UI scenarios can use which API

| API                               | Speeds up / cleans up                                                 |
|-----------------------------------|-----------------------------------------------------------------------|
| Login                             | Skip UI login in every non-login scenario (put token in localStorage) |
| Remove from cart / get cart count | Start every cart scenario with an empty cart                          |
| Create order                      | Order History scenarios start with an existing order, no UI checkout  |
| Delete order                      | Clean up orders created by E2E-01 and order scenarios                 |
| Get orders for customer           | Verify orders without the UI; HIST-05 security check                  |