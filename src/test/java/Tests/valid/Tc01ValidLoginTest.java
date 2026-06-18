package Tests.valid;

import Pages.P01_HomePage;
import Tests.BaseTest;
import Utilities.dataUtils;
import Utilities.logUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Tc01ValidLoginTest extends BaseTest {
    @Test
    public void verifyUserCanLoginSuccessfully() {
        logUtils.info(">>> STARTED TEST: verifyUserCanLoginSuccessfully");
        String userEmail = dataUtils.getJsonData("User.json", "email");
        String userPass = dataUtils.getJsonData("User.json", "password");
        logUtils.info("Loaded test data successfully. Target Email: [" + userEmail + "]");
        logUtils.info("Navigating through login flow...");
        new P01_HomePage(driver)
                .clickOnLogin()
                .loginAs(userEmail, userPass);
        logUtils.info("Validating login success via 'Log out' button visibility...");
        boolean isLogOutDisplayed = driver.findElement(org.openqa.selenium.By.className("ico-logout")).isDisplayed();
        Assert.assertTrue(isLogOutDisplayed, "The login failed, and the 'Log out' button did not appear");
        logUtils.info("PASSED TEST: User logged in successfully. Actual data confirmed.");
    }
}