package io.github.binduj3.letsshop.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.binduj3.letsshop.context.TestContext;
import io.github.binduj3.letsshop.models.RegistrationData;
import io.github.binduj3.letsshop.pages.PageManager;
import io.github.binduj3.letsshop.utils.TestDataFactory;
import io.github.binduj3.letsshop.utils.TestDataReader;

import static org.junit.jupiter.api.Assertions.assertTrue;

;

public class RegistrationSteps {

    private final PageManager pages;
    private final TestContext context;

    public RegistrationSteps(PageManager pages, TestContext context) {
        this.pages = pages;
        this.context = context;
    }

    @Given("the user is on the registration page")
    public void theUserIsOnTheRegistrationPage() {
        pages.loginPage().proceedToRegisterPage();
        assertTrue(pages.registrationPage().isDisplayed(), "Registration page is not displayed");
    }

    @When("the user registers with the following details")
    public void theUserRegistersWithTheFollowingDetails(RegistrationData registrationData) {
        // Deliberately hard-coded: REG-02 is kept as a reference example of DataTable → POJO.
        // Other scenarios build the email from testdata/users.json.
        String email = "test" + System.currentTimeMillis() + "@example.com";
        context.setRegisteredEmail(email);
        pages.registrationPage().register(registrationData, email);
    }

    @Then("the account is created successfully")
    public void theAccountIsCreatedSuccessfully() {
        assertTrue(pages.registrationPage().isAccountCreated(), "Account was not created");
    }

    @Given("a new user is registered from the test data file")
    public void aNewUserIsRegistered() {
        RegistrationData user = TestDataReader.Users.user();
        registerNewUser(user, TestDataFactory.uniqueEmail(user));
    }

    @When("the user logs in with the new account")
    public void theUserLogsInWithTheNewAccount() {
        pages.loginPage().proceedToLoginPage();
        pages.loginPage().login(context.getRegisteredEmail(), context.getRegisteredPassword());
    }


    @Given("a new user is registered with generated data")
    public void aNewUserIsRegisteredWithGeneratedData() {
        RegistrationData user = TestDataFactory.newUser();
        registerNewUser(user, TestDataFactory.uniqueEmail(user));
    }

    private void registerNewUser(RegistrationData user, String email) {
        pages.loginPage().proceedToRegisterPage();
        pages.registrationPage().register(user, email);
        assertTrue(pages.registrationPage().isAccountCreated(), "Account was not created for " + email);
        context.setRegisteredEmail(email);
        context.setRegisteredPassword(user.password());
    }
}
