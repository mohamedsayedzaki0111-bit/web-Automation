package Tests.invalid;

import Pages.P01_HomePage;
import Tests.BaseTest;
import Utilities.logUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Tc07CheckoutTermsTest extends BaseTest {

    @Test
    public void verifyCheckoutWithoutAgreeingToTerms() {
        logUtils.info(">>> STARTED TEST: verifyCheckoutWithoutAgreeingToTerms");

        String productName = "14.1-inch Laptop";
        String expectedWarning = "Please accept the terms of service before the next step.";

        logUtils.info("Target product: [" + productName + "]");

        String actualWarning = new P01_HomePage(driver)
                .searchForProduct(productName)
                .openProduct(productName)
                .addToCartButton()
                .goToCart()
                .clickCheckout()
                .getTermsWarningText();

        logUtils.info("Actual warning message captured: [" + actualWarning + "]");

        Assert.assertTrue(actualWarning.contains(expectedWarning),
                "The warning message did not appear. Actual: " + actualWarning);

        logUtils.info(">>> PASSED TEST: System successfully blocked checkout.");
    }
}