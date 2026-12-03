package io.github.binduj3.letsshop.pages;

import io.github.binduj3.letsshop.models.RegistrationData;
import io.github.binduj3.letsshop.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import static io.github.binduj3.letsshop.driver.DriverManager.getDriver;

public class RegistrationPage extends BasePage {
    @FindBy(id = "firstName")
    public WebElement firstNameLoc;

    @FindBy(id = "lastName")
    public WebElement lastNameLoc;

    @FindBy(id = "userEmail")
    public WebElement emailLoc;

    @FindBy(id = "userMobile")
    public WebElement phoneNumberLoc;

    @FindBy(xpath = "//select[@formcontrolname='occupation']")
    public WebElement occupationLoc;

    @FindBy(xpath = "//input[@type='radio']")
    public WebElement genders;

    @FindBy(id = "userPassword")
    public WebElement passwordLoc;

    @FindBy(id = "confirmPassword")
    public WebElement confirmPasswordLoc;

    @FindBy(xpath = "//input[@type='checkbox']")
    public WebElement ageCheckBoxLoc;

    @FindBy(xpath = "//div[contains(@class,'login-wrapper')]/h1")
    public WebElement accountCreatedMessage;

    @FindBy(id = "login")
    public WebElement loginBtn;

    public boolean isDisplayed()
    {
        try {
            waitForUrl(ConfigReader.read("registrationUrl"));
            return true;
        }
        catch (TimeoutException e)
        {
            return false;
        }
    }

    public boolean isAccountCreated() {
        try {
            waitForTextToBe(accountCreatedMessage, "Account Created Successfully");
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void register(RegistrationData data,String email)
    {
        log.info("Registering {} {} as {}", data.firstName(), data.lastName(), email);
        sendText(data.firstName(),firstNameLoc);
        sendText(data.lastName(),lastNameLoc);
        sendText(email,emailLoc);
        sendText(data.phone(),phoneNumberLoc);
        sendText(data.password(),passwordLoc);
        sendText(data.password(),confirmPasswordLoc);

         Select occupation= new Select(occupationLoc);
         occupation.selectByVisibleText(data.occupation());

        click(getDriver().findElement(By.xpath("//input[@type='radio' and @value='" + data.gender() + "']")));
        click(ageCheckBoxLoc);
        click(loginBtn);
    }


}
