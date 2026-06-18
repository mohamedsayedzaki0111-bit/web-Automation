package Tests.valid;

import Pages.P01_HomePage;
import Pages.P05_CartPage;
import Tests.BaseTest;
import Utilities.logUtils;
import Utilities.utility;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Tc05RemoveProductTest extends BaseTest {

    private static final String BASE_URL = "https://demowebshop.tricentis.com/";
    private static final String PRODUCT_NAME = "14.1-inch Laptop";
    private static final String EMPTY_CART_MSG = "Your Shopping Cart is empty!";

    private P01_HomePage homePage;

    @BeforeMethod
    public void prepareCart() {
        logUtils.info(">>> STARTING PRE-CONDITION: Preparing shopping cart...");
        homePage = new P01_HomePage(driver);

        homePage.goToCart();
        new P05_CartPage(driver).clearAllItemsInCart();

        driver.get(BASE_URL);
        logUtils.info("PRE-CONDITION COMPLETED SUCCESSFULLY.");
    }

    @Test
    public void verifyRemoveProductFromCart() {
        logUtils.info(">>> START TEST: verifyRemoveProductFromCart");

        homePage.searchForProduct(PRODUCT_NAME);

        logUtils.info("Opening product: " + PRODUCT_NAME);
        utility.clicking(driver, By.linkText(PRODUCT_NAME));

        logUtils.info("Adding product to cart...");
        utility.clicking(driver, By.id("add-to-cart-button-31"));

        logUtils.info("Removing product from cart...");

        String emptyMsg = homePage
                .goToCart()
                .tickRemoveAndUpdate()
                .getEmptyMessage();

        logUtils.info("Cart message: " + emptyMsg);

        Assert.assertTrue(
                emptyMsg.contains(EMPTY_CART_MSG),
                "Product was not removed successfully!"
        );

        logUtils.info(">>> TEST PASSED SUCCESSFULLY");
    }
}