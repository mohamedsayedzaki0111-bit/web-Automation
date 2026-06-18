package Tests.valid;

import Pages.P04_ProductPage;
import Tests.BaseTest;
import Utilities.logUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Tc04AddToCartTest extends BaseTest {

    @Test
    public void testAddProductToCart() {
        logUtils.info(">>> STARTED TEST: testAddProductToCart");

        logUtils.info("Navigating to Books section to add product...");
        P04_ProductPage productPage = new P04_ProductPage(driver);

        productPage.openBooksSection()
                .addToCartButton();

        logUtils.info("Fetching validation message from the top notification bar...");
        String actualSuccessMessage = productPage.getSuccessMessage();
        logUtils.info("Actual notification text found: [" + actualSuccessMessage + "]");

        Assert.assertEquals(actualSuccessMessage,
                "The product has been added to your shopping cart",
                "Success message is wrong!");

        logUtils.info(">>> PASSED TEST: Product successfully added to cart while logged in.");
    }
}