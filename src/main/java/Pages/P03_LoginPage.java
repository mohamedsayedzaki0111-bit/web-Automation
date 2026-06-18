package Pages;

import Utilities.utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class P03_LoginPage {

    private final WebDriver driver;

    private final By emailField = By.id("Email");
    private final By passwordField = By.id("Password");
    private final By loginBtn = By.cssSelector("input.login-button");
    private final By errorSummary = By.cssSelector(".validation-summary-errors");

    public P03_LoginPage(WebDriver driver) {
        this.driver = driver;

    }

    public P01_HomePage loginAs(String email, String pass) {

        utility.clearData(driver, emailField);
        utility.sendData(driver, emailField, email);
        utility.clearData(driver, passwordField);
        utility.sendData(driver, passwordField, pass);
        utility.clicking(driver, loginBtn);
        return new P01_HomePage(driver);
    }

    public String getErrorMessage() {
        return utility.getText(driver, errorSummary).trim();

    }

}
