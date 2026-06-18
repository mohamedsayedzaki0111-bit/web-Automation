package Tests.valid;

import Pages.P01_HomePage;
import Pages.P06_CheckoutPage;
import Tests.BaseTest;
import Utilities.logUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Tc06CheckoutTest extends BaseTest {

    @Test
    public void verifyCompleteCheckout() {
        logUtils.info(">>> STARTED TEST: verifyCompleteCheckout (End-to-End Flow)");

        String productName = "14.1-inch Laptop";
        logUtils.info("Target product name: [" + productName + "]");

        logUtils.info("Executing checkout prerequisites via Fluent navigation...");

        P06_CheckoutPage checkoutPage = new P01_HomePage(driver)
                .searchForProduct(productName)
                .openProduct(productName)
                .addToCartButton()
                .goToCart()
                .goToCheckout();

        logUtils.info("Initiating automated confirmation for all checkout steps...");
        checkoutPage.confirmAllSteps();
        logUtils.info("All checkout sections submitted successfully.");

        logUtils.info("Fetching final order success message");
        String actualMessage = checkoutPage.getSuccessMessage();
        String expectedMessage = "Your order has been successfully processed!";

        Assert.assertTrue(actualMessage.contains(expectedMessage),
                "The payment process failed! Message: " + actualMessage);

        String orderNumber = checkoutPage.getOrderNumber();
        logUtils.info("Order placed successfully! " + orderNumber);

        logUtils.info(">>> PASSED TEST: End-to-End Checkout completed.");
    }
}