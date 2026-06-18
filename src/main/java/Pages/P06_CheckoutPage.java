package Pages;

import Utilities.utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P06_CheckoutPage {
    private final WebDriver driver;


    private final By billingContinue = By.cssSelector("input[onclick='Billing.save()']");
    private final By shippingContinue = By.cssSelector("input[onclick='Shipping.save()']");
    private final By shippingMethodContinue = By.cssSelector("input[onclick='ShippingMethod.save()']");
    private final By paymentMethodContinue = By.cssSelector("input[onclick='PaymentMethod.save()']");
    private final By paymentInfoContinue = By.cssSelector("input[onclick='PaymentInfo.save()']");
    private final By confirmOrderBtn = By.cssSelector("input[onclick='ConfirmOrder.save()']");
    private final By successMessage = By.xpath("//strong[text()='Your order has been successfully processed!']");
    private final By orderNumberLabel = By.cssSelector(".order-completed-page .details li:first-child");

    public P06_CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public P06_CheckoutPage confirmAllSteps() {
        utility.clicking(driver, billingContinue);
        utility.clicking(driver, shippingContinue);
        utility.clicking(driver, shippingMethodContinue);
        utility.clicking(driver, paymentMethodContinue);
        utility.clicking(driver, paymentInfoContinue);
        utility.clicking(driver, confirmOrderBtn);
        utility.isDisplayed(driver, successMessage);

        return this;
    }

    public String getSuccessMessage() {
        return utility.getText(driver, successMessage);
    }

    public String getOrderNumber() {
        return utility.getText(driver, orderNumberLabel);
    }
}