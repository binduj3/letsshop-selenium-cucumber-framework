package io.github.binduj3.letsshop.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.binduj3.letsshop.api.AuthApi;
import io.github.binduj3.letsshop.api.models.LoginResponse;
import io.github.binduj3.letsshop.context.TestContext;
import io.github.binduj3.letsshop.utils.ConfigReader;
import io.github.binduj3.letsshop.pages.PageManager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {

    private final PageManager pages;
    private final TestContext context;

    public LoginSteps(PageManager pages, TestContext context) {
        this.pages = pages;
        this.context =context;
    }

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        assertTrue(pages.loginPage().isDisplayed(), "Login page is not displayed");
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {
        String email = ConfigReader.read("email");
        context.setRegisteredEmail(email);
        pages.loginPage().login(email, ConfigReader.read("LETSSHOP_PASSWORD"));
    }

     @Given("the user is logged in")
    public void theUserIsLoggedIn() {
        String email = ConfigReader.read("email");
        context.setRegisteredEmail(email);
        pages.loginPage().login(email, ConfigReader.read("LETSSHOP_PASSWORD"));
        assertTrue(pages.dashboardPage().isDisplayed());
    }

    @When("the user logs in with email {string} and password {string}")
    public void theUserLogsInWithEmailAndPassword(String email, String password) {
       pages.loginPage().login(email, password);
    }

    @Then("the login error {string} is shown")
    public void theLoginErrorIsShown(String errorMessage) {
    assertEquals(errorMessage,pages.loginPage().getToastMessage(),"Wrong login error message");
    }

    @Then("the login error {string} is shown {string}")
    public void theLoginErrorIsShown(String errorMessage, String field) {
     String message="";
     switch (field)
     {
         case "email": message= pages.loginPage().getEmailErrorMessage();break;
         case "password":message= pages.loginPage().getPasswordErrorMessage();break;
         default : throw new IllegalArgumentException("Unknown field: " + field);
     }

     assertEquals(errorMessage,message,"Wrong login error message");
    }

    @Given("the user is logged in through the API")
    public void theUserIsLoggedInThroughTheAPI() {
        LoginResponse response = AuthApi.login(ConfigReader.read("email"), ConfigReader.read("LETSSHOP_PASSWORD"));
        context.setToken(response.token());       // so API steps later in the scenario can reuse it
        context.setUserId(response.userId());

        pages.loginPage().loginWithToken(response.token());
        assertTrue(pages.dashboardPage().isLoggedIn(), "Token login failed: the dashboard never showed logged-in content");
    }
}
