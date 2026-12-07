package io.github.binduj3.letsshop.api;

import io.github.binduj3.letsshop.api.models.AllProductsRequest;
import io.github.binduj3.letsshop.api.models.AllProductsResponse;
import io.github.binduj3.letsshop.api.models.ProductItem;

import static io.restassured.RestAssured.given;

public final class ProductApi {

    private static final String GET_ALL_PRODUCTS = "/api/ecom/product/get-all-products";

    private ProductApi() {
    }

    /** Products matching the request's filters; fails if the status isn't 200. */
    public static AllProductsResponse getProducts(String token, AllProductsRequest request) {
        return given().spec(ApiSpecs.withToken(token))
                .body(request)
                .when()
                .post(GET_ALL_PRODUCTS)
                .then()
                .statusCode(200)
                .extract()
                .as(AllProductsResponse.class);
    }

    /** ID of the product with exactly this name; throws if it isn't found. */
    public static String getProductId(String token, String productName) {
        return getProducts(token, AllProductsRequest.byName(productName))
                .data().stream()
                .filter(p -> p.productName().equals(productName))
                .map(ProductItem::_id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productName));
    }
}