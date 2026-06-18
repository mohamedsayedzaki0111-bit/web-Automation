package Tests.valid;

import Pages.P01_HomePage;
import Tests.BaseTest;
import Utilities.logUtils;
import Utilities.utility;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Tc02SearchTest extends BaseTest {

    @Test
    public void testSearchForLaptop() {
        logUtils.info(">>> STARTED TEST: testSearchForLaptop");

        String productName = "14.1-inch Laptop";
        logUtils.info("Target product to search: [" + productName + "]");

        logUtils.info("Submitting search query for: [" + productName + "]");
        new P01_HomePage(driver)
                .searchForProduct(productName);

        logUtils.info("Validating search result page title");
        String pageTitle = utility.getText(driver, By.tagName("h1"));
        logUtils.info("Actual page heading found: [" + pageTitle + "]");
        Assert.assertTrue(pageTitle.contains("Search"), "The search page didn't open");

        logUtils.info("Checking visibility of product link text in results...");
        boolean isProductVisible = utility.isDisplayed(driver, By.linkText(productName));
        logUtils.info("Is target product visible? [" + isProductVisible + "]");
        Assert.assertTrue(isProductVisible, "The product did not appear in the search results.");

        logUtils.info(" PASSED TEST: Search functionality verified. Product is visible in results.");
    }
}