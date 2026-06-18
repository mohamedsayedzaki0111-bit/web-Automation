package Tests.E2E;

import Pages.*;
import Tests.BaseTest;
import Utilities.dataUtils;
import Utilities.logUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class E2E extends BaseTest {

    @Test
    public void FullCheckout() {
        String email = dataUtils.getJsonData("User.json", "email");
        String password = dataUtils.getJsonData("User.json", "password");
        String productName = "14.1-inch Laptop";

        new P01_HomePage(driver).clickOnLogin();
        new P03_LoginPage(driver).loginAs(email, password);
        logUtils.info("Logged in successfully with: " + email);

        new P01_HomePage(driver).searchForProduct(productName);
        new P02_ResultPage(driver).openProduct(productName);
        new P04_ProductPage(driver).addToCart();
        logUtils.info("Product added: " + productName);

        new P01_HomePage(driver).goToCart();
        new P05_CartPage(driver).goToCheckout();
        P06_CheckoutPage checkoutPage = new P06_CheckoutPage(driver);
        checkoutPage.confirmAllSteps();
        logUtils.info("Checkout process completed");

        String actualMessage = checkoutPage.getSuccessMessage();
        String orderNumber = checkoutPage.getOrderNumber();

        Assert.assertTrue(actualMessage.contains("successfully"),
                "Checkout failed! Expected success message, but found: " + actualMessage);

        Assert.assertNotNull(orderNumber, "Order number is missing!");

        logUtils.info("Test Passed! Order Number: " + orderNumber);
    }
}