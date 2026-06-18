package Pages;

import Utilities.utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class P01_HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By loginLink = By.className("ico-login");
    private final By logoutLink = By.className("ico-logout");
    private final By searchField = By.id("small-searchterms");
    private final By searchBtn = By.cssSelector(".button-1.search-box-button");
    private final By shoppingCartLink = By.className("ico-cart");
    private final By newsletterInput = By.id("newsletter-email");
    private final By subscribeBtn = By.id("newsletter-subscribe-button");
    private final By newsletterResult = By.id("newsletter-result-block");

    public P01_HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public P03_LoginPage clickOnLogin() {

        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
        return new P03_LoginPage(driver);
    }

    public P02_ResultPage searchForProduct(String productName) {
        utility.sendData(driver, searchField, productName);
        utility.clicking(driver, searchBtn);
        return new P02_ResultPage(driver);
    }

    public P01_HomePage subscribeToNewsletter(String email) {
        utility.clearData(driver, newsletterInput);
        utility.sendData(driver, newsletterInput, email);
        utility.clicking(driver, subscribeBtn);
        return this;
    }

    public String getNewsletterResultMessage() {

        return wait.until(driver -> {
            String text = driver.findElement(newsletterResult)
                    .getText()
                    .trim();

            return text.isEmpty() ? null : text;
        });
    }

    public P04_ProductPage openProductPage(String url) {
        driver.get(url);
        return new P04_ProductPage(driver);
    }

    public P05_CartPage goToCart() {
        utility.clicking(driver, shoppingCartLink);
        return new P05_CartPage(driver);
    }

    public P01_HomePage openHomePage() {
        driver.get("https://demowebshop.tricentis.com/");
        return this;
    }

    public void logout() {
        if (!driver.findElements(logoutLink).isEmpty()) {
            driver.findElement(logoutLink).click();
        }
    }
}

