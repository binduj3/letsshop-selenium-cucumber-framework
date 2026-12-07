package io.github.binduj3.letsshop.api;

import io.github.binduj3.letsshop.utils.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/** Shared settings for every API call: base URL, JSON, logging, and the auth header. */
public final class ApiSpecs {

    // Log full request + response ONLY when a check fails, and never print the token
    private static final RestAssuredConfig CONFIG = RestAssuredConfig.config()
            .logConfig(LogConfig.logConfig()
                    .blacklistHeader("Authorization")
                    .enableLoggingOfRequestAndResponseIfValidationFails(LogDetail.ALL));

    private ApiSpecs() { }

    /** For calls without login (e.g. the login call itself). */
    public static RequestSpecification base() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigReader.readOrDefault("apiBaseUrl", "https://rahulshettyacademy.com"))
                .setContentType(ContentType.JSON)
                .setConfig(CONFIG)
                .build();
    }

    /** For every call after login: base settings + the Authorization header. */
    public static RequestSpecification withToken(String token) {
        return new RequestSpecBuilder()
                .addRequestSpecification(base())
                .addHeader("Authorization", token)
                .build();
    }
}