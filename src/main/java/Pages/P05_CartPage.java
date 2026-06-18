package Pages;

import Utilities.utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class P05_CartPage {

    private final WebDriver driver;

    private final By termsCheckbox = By.id("termsofservice");
    private final By checkoutBtn = By.id("checkout");
    private final By couponInput = By.name("discountcouponcode");
    private final By applyCouponBtn = By.name("applydiscountcouponcode");
    private final By couponMessage = By.xpath("//*[contains(@class,'message') or contains(@class,'error') or contains(@class,'result')]");
    private final By removeCheckbox = By.name("removefromcart");
    private final By updateCartBtn = By.name("updatecart");
    private final By emptyCartMsg = By.className("order-summary-content");
    private final By termsWarningBox = By.id("terms-of-service-warning-box");

    public P05_CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public P05_CartPage clickCheckout() {
        utility.clicking(driver, checkoutBtn);
        return this;
    }

    public P06_CheckoutPage goToCheckout() {

        utility.clicking(driver, termsCheckbox);
        utility.clicking(driver, checkoutBtn);
        return new P06_CheckoutPage(driver);
    }

    public P05_CartPage applyDiscountCode(String code) {

        utility.clearData(driver, couponInput);
        utility.sendData(driver, couponInput, code);
        utility.clicking(driver, applyCouponBtn);

        return this;
    }

    public String getCouponErrorMessage() {
        return utility.getText(driver, couponMessage).trim();
    }

    public P05_CartPage tickRemoveAndUpdate() {


        utility.clicking(driver, removeCheckbox);
        utility.clicking(driver, updateCartBtn);
        return this;
    }

    public String getEmptyMessage() {

        return utility.getText(driver, emptyCartMsg).trim();
    }

    public String getTermsWarningText() {

        return utility.getText(driver, termsWarningBox).trim();
    }

    public void clearAllItemsInCart() {
        List<WebElement> removeCheckboxes = driver.findElements(removeCheckbox);

        if (!removeCheckboxes.isEmpty()) {
            for (WebElement checkbox : removeCheckboxes) {
                if (!checkbox.isSelected()) {
                    checkbox.click();
                }
            }
            utility.clicking(driver, updateCartBtn);
        }
    }
}