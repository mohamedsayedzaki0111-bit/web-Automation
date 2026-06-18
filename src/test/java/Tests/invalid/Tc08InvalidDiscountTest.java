package Tests.invalid;

import Pages.P01_HomePage;
import Tests.BaseTest;
import Utilities.logUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Tc08InvalidDiscountTest extends BaseTest {

    @Test
    public void verifyInvalidDiscountCode() {
        logUtils.info(">>> STARTED TEST: verifyInvalidDiscountCode");

        String productName = "14.1-inch Laptop";
        String invalidCode = "ITI_INVALID_2026";
        String expectedMessage = "The coupon code you entered couldn't be applied to your order";

        logUtils.info("Target product: [" + productName + "] | Fake coupon code: [" + invalidCode + "]");

        String actualMessage = new P01_HomePage(driver)
                .searchForProduct(productName)
                .openProduct(productName)
                .addToCartButton()
                .goToCart()
                .applyDiscountCode(invalidCode)
                .getCouponErrorMessage();

        logUtils.info("Actual coupon response captured: [" + actualMessage + "]");

        Assert.assertEquals(actualMessage.trim(), expectedMessage,
                "Incorrect coupon validation message.");

        logUtils.info(">>> PASSED TEST: System safely processed and rejected the invalid discount code.");
    }
}