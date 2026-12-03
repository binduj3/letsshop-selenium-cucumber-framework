package io.github.binduj3.letsshop.pages;

import io.github.binduj3.letsshop.utils.ConfigReader;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import static io.github.binduj3.letsshop.driver.DriverManager.getDriver;


public class LoginPage extends BasePage {

    @FindBy(id = "userEmail")
    public WebElement emailField;

    @FindBy(id = "userPassword")
    public WebElement passwordField;

    @FindBy(id = "login")
    public WebElement loginButton;

    @FindBy(css = "div.toast-message")
    public WebElement toastLocator;

    @FindBy(xpath = "//input[@id='userEmail']/following-sibling::div[contains(@class,'invalid-feedback')]")
    public WebElement emailErrorMessage;

    @FindBy(xpath = "//input[@id='userPassword']/following-sibling::div[contains(@class,'invalid-feedback')]")
    public WebElement passwordErrorMessage;

    @FindBy(xpath = "//a[@routerlink='/auth/register']")
    public WebElement registerButton;

    public void login(String email, String password) {
        log.info("Logging in as {}", email);
        sendText(email, emailField);
        sendText(password, passwordField);
        click(loginButton);
    }

    public boolean isDisplayed() {
        try {
            waitForUrl(ConfigReader.read("url"));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getToastMessage()
    {
        waitForElementToBeVisible(toastLocator);
        return toastLocator.getText().trim();
    }

    public String getEmailErrorMessage()
    {
        waitForElementToBeVisible(emailErrorMessage);
        return emailErrorMessage.getText().trim();
    }

    public String getPasswordErrorMessage()
    {
        waitForElementToBeVisible(passwordErrorMessage);
       return passwordErrorMessage.getText().trim();
    }

    public void proceedToRegisterPage()
    {
        click(registerButton);
    }

    public void proceedToLoginPage()
    {
        getDriver().get(ConfigReader.read("url"));
    }
}
