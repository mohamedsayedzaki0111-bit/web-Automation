package Tests.valid;

import Pages.P04_ProductPage;
import Tests.BaseTest;
import Utilities.logUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Tc03SortingTest extends BaseTest {

    @Test
    public void verifySortingAtoZ() {
        logUtils.info(">>> STARTED TEST: verifySortingAtoZ");

        logUtils.info("Navigating to Desktops category page...");
        driver.get("https://demowebshop.tricentis.com/desktops");

        P04_ProductPage productPage = new P04_ProductPage(driver);
        logUtils.info("Applying product sorting filter option: [Name: A to Z]...");
        productPage.sortProductsBy("Name: A to Z");

        logUtils.info("Fetching actual product names from the UI results...");
        List<String> actualNames = productPage.getProductNames();
        logUtils.info("Actual products found on page: " + actualNames);

        logUtils.info("Creating expected sorted list using Java Collections framework...");
        List<String> expectedNames = new ArrayList<>(actualNames);
        Collections.sort(expectedNames);
        logUtils.info("Expected sorted order should be: " + expectedNames);

        logUtils.info("Comparing actual UI sorting with expected programmatic sorting...");
        Assert.assertEquals(actualNames, expectedNames, "The order is incorrect.");

        logUtils.info(">>> PASSED TEST: Product sorting from A to Z verified successfully.");
    }
}