package io.github.binduj3.letsshop.api;

import io.github.binduj3.letsshop.api.models.*;

import java.util.List;

import static io.restassured.RestAssured.given;

public final class OrderApi {

    private static final String ORDER = "/api/ecom/order/";

    private OrderApi() {
    }

    /**
     * Successful order creation: fails if the status isn't 201, returns the created order IDs.
     */
    public static CreateOrderResponse createOrder(String token, List<OrderItem> orders) {
        return given().spec(ApiSpecs.withToken(token))
                .body(new CreateOrderRequest(orders))
                .when()
                .post(ORDER + "create-order")
                .then()
                .statusCode(201)
                .extract()
                .as(CreateOrderResponse.class);
    }

    /**
     * Successful order deletion: fails if the status isn't 200, returns the delete confirmation.
     */
    public static DeleteOrderResponse deleteOrder(String token, String orderId) {
        return given().spec(ApiSpecs.withToken(token))
                .pathParam("orderId", orderId)
                .when()
                .delete(ORDER + "delete-order/{orderId}")
                .then()
                .statusCode(200)
                .extract()
                .as(DeleteOrderResponse.class);
    }

}