package Pages;

import Utilities.utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P02_ResultPage {

    private final WebDriver driver;
    private final By ResultsMessage = By.cssSelector(".result");

    public P02_ResultPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getNoResultsMessage() {
        String message = utility.getText(driver, ResultsMessage);
        return message.isBlank() ? "No message found" : message;
    }

    public P04_ProductPage openProduct(String productName) {

        utility.clicking(driver, By.linkText(productName));

        return new P04_ProductPage(driver);
    }
}