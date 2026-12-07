package io.github.binduj3.letsshop.api;

import io.github.binduj3.letsshop.api.models.LoginRequest;
import io.github.binduj3.letsshop.api.models.LoginResponse;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

/** Login endpoint. Steps call these methods; no step builds HTTP requests itself. */
public final class AuthApi {

    private static final String LOGIN = "/api/ecom/auth/login";

    private AuthApi() { }

    /** Successful login: fails if the status isn't 200, returns token + userId. */
    public static LoginResponse login(String email, String password) {
        return given()
                .spec(ApiSpecs.base())
                .body(new LoginRequest(email, password))
                .when()
                .post(LOGIN)
                .then()
                .statusCode(200)
                .extract()
                .as(LoginResponse.class);
    }

    /** Any login attempt (also wrong passwords): returns the raw response so the test can check it. */
    public static Response loginRaw(String email, String password) {
        return given()
                .spec(ApiSpecs.base())
                .body(new LoginRequest(email, password))
                .when()
                .post(LOGIN);
    }
}