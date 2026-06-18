package Tests.invalid;

import Pages.P01_HomePage;
import Pages.P04_ProductPage;
import Tests.BaseTest;
import Utilities.logUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Tc09NegativeQuantityTest extends BaseTest {

    @Test
    public void verifyNegativeQuantityRejected() {
        String negativeQty = "-5";
        logUtils.info(">>> STARTED TEST: verifyNegativeQuantityRejected");

        String productName = "14.1-inch Laptop";
        logUtils.info("Target product: [" + productName + "]");

        P04_ProductPage productPage = new P01_HomePage(driver)
                .searchForProduct(productName)
                .openProduct(productName);

        logUtils.info("Attempting to enter an invalid negative quantity: [" + negativeQty + "]...");
        productPage.enterQuantity(negativeQty)
                .addToCart();

        logUtils.info("Fetching validation error message...");
        String actualError = productPage.getErrorMessage();
        logUtils.info("Actual response captured: [" + actualError + "]");

        Assert.assertTrue(actualError.contains("Quantity should be positive") || actualError.contains("error"),
                "Error: The system allowed adding a negative quantity. Actual: " + actualError);

        logUtils.info(">>> PASSED TEST: System correctly blocked negative quantity entry.");
    }
}