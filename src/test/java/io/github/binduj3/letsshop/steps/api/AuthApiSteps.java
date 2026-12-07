package io.github.binduj3.letsshop.steps.api;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.binduj3.letsshop.api.AuthApi;
import io.github.binduj3.letsshop.api.models.LoginResponse;
import io.github.binduj3.letsshop.context.TestContext;
import io.github.binduj3.letsshop.utils.ConfigReader;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class AuthApiSteps {

    private final TestContext context;

    public AuthApiSteps(TestContext context) {
        this.context = context;
    }

    @When("the user logs in through the API")
    public void theUserLogsInThroughTheAPI() {
        String email = ConfigReader.read("email");
        context.setRegisteredEmail(email);

        LoginResponse response = AuthApi.login(email, ConfigReader.read("LETSSHOP_PASSWORD"));

        context.setToken(response.token());
        context.setUserId(response.userId());
    }

    @Then("a token and user id are returned")
    public void aTokenAndUserIdAreReturned() {
        assertNotNull(context.getToken(), "Token should be returned");
        assertFalse(context.getToken().isBlank(), "Token should not be blank");

        assertNotNull(context.getUserId(), "User ID should be returned");
        assertFalse(context.getUserId().isBlank(), "User ID should not be blank");
          return;
    }
}
