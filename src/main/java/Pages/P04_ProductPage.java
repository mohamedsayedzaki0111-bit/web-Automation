package Pages;

import Utilities.utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import java.util.List;

public class P04_ProductPage {
    private final WebDriver driver;
    private final By quantityField = By.cssSelector(".qty-input");
    private final By addToCartBtn = By.cssSelector(".add-to-cart-button");
    private final By shoppingCart = By.className("ico-cart");
    private final By productTitles = By.cssSelector(".product-title a");
    private final By errorNotification = By.cssSelector(".bar-notification.error p");
    private final By successNotification = By.cssSelector(".bar-notification.success p");
    private final By booksMenu = By.cssSelector("a[href='/books']");
    private final By addLaptopToCartBtn = By.id("add-to-cart-button-31");
    private final By addToCartButton = By.cssSelector("input[value='Add to cart']");

    public P04_ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public P04_ProductPage openBooksSection() {
        utility.clicking(driver, booksMenu);
        return this;
    }


    public P04_ProductPage enterQuantity(String qty) {
        driver.findElement(quantityField).clear();
        utility.sendData(driver, quantityField, qty);
        return this;
    }

    public P04_ProductPage addToCart() {
        utility.clicking(driver, addToCartBtn);
        return this;
    }


    public P05_CartPage goToCart() {
        utility.clicking(driver, shoppingCart);
        return new P05_CartPage(driver);
    }

    public List<String> getProductNames() {
        return utility.getAllTexts(driver, productTitles);
    }

    public String getErrorMessage() {
        return utility.getText(driver, errorNotification);
    }

    public String getSuccessMessage() {
        return utility.getText(driver, successNotification);
    }

    public P04_ProductPage sortProductsBy(String sortOption) {

        utility.selectByVisibleText(driver, By.id("products-orderby"), sortOption);

        return this;
    }


    public P04_ProductPage addToCartButton() {

        utility.clicking(driver, addToCartButton);

        return new P04_ProductPage(driver);
    }


}