package Tests.invalid;

import Pages.P01_HomePage;
import Pages.P03_LoginPage;
import Tests.BaseTest;
import Utilities.dataUtils;
import Utilities.logUtils;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Tc12InvalidLoginTest extends BaseTest {
    @BeforeMethod
    public void prepareEnvironment() {
        driver.get("https://demowebshop.tricentis.com/");

        new P01_HomePage(driver).logout();
    }

    @Test
    public void verifyLoginWithInvalidCredentials() {
        logUtils.info("STARTED TEST: verifyLoginWithInvalidCredentials (Negative Test)");

        String validEmail = dataUtils.getJsonData("User.json", "email");
        String invalidPass = dataUtils.getJsonData("User.json", "invalidPassword");
        logUtils.info("Loaded invalid credentials. Testing with Email: [" + validEmail + "]");

        logUtils.info("Navigating to Login page...");
        P03_LoginPage loginPage = new P01_HomePage(driver)
                .clickOnLogin();

        logUtils.info("Attempting login with intentional wrong credentials...");
        loginPage.loginAs(validEmail, invalidPass);

        logUtils.info("Fetching validation error message from the UI...");
        String actualError = loginPage.getErrorMessage();
        String expectedPart = "Login was unsuccessful";
        logUtils.info("Actual error message captured: [" + actualError + "]");

        logUtils.info("Verifying that the error message contains: [" + expectedPart + "]");
        Assert.assertTrue(actualError.contains(expectedPart), "The error message didn't appear correct " + actualError);

        logUtils.info(">>> PASSED TEST: Invalid login rejected successfully as expected.");
    }
}