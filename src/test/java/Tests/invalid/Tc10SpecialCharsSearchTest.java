package Tests.invalid;

import Pages.P01_HomePage;
import Tests.BaseTest;
import Utilities.logUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Tc10SpecialCharsSearchTest extends BaseTest {

    @Test
    public void verifySearchWithSpecialCharacters() {
        logUtils.info(">>> STARTED TEST: verifySearchWithSpecialCharacters");

        String specialChars = "@#$%^&*()";
        String expectedMessage = "No products were found that matched your criteria.";
        logUtils.info("Target special character query: [" + specialChars + "]");

        logUtils.info("Submitting special characters search query via active session...");
        String actualMessage = new P01_HomePage(driver)
                .searchForProduct(specialChars)
                .getNoResultsMessage();

        logUtils.info("Fetching search results feedback from UI...");
        logUtils.info("Actual message captured from page: [" + actualMessage + "]");

        logUtils.info("Comparing actual feedback with expected safety message...");
        Assert.assertEquals(actualMessage, expectedMessage, "The system did not handle special characters correctly");

        logUtils.info(">>> PASSED TEST: Special characters query handled safely without system errors.");
    }
}