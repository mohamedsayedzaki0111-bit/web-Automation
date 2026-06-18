package Tests.invalid;

import Pages.P01_HomePage;
import Tests.BaseTest;
import Utilities.logUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Tc11NewsletterTest extends BaseTest {

    @Test
    public void verifyNewsletterWithInvalidEmail() {
        logUtils.info(">>> STARTED TEST: verifyNewsletterWithInvalidEmail");

        String invalidNewsletterEmail = "test-invalid-email";
        logUtils.info("Target invalid newsletter input: [" + invalidNewsletterEmail + "]");

        logUtils.info("Submitting invalid email to Newsletter field via active session...");
        String actualMessage = new P01_HomePage(driver)
                .subscribeToNewsletter(invalidNewsletterEmail)
                .getNewsletterResultMessage();

        logUtils.info("Fetching newsletter verification feedback from UI...");
        logUtils.info("Actual newsletter response captured: [" + actualMessage + "]");

        logUtils.info("Analyzing text for validation keywords (expecting word 'valid' to dictate failure)...");
        Assert.assertEquals(actualMessage.trim(),
                "Enter valid email",
                "The expected message did not appear. Actual response: " + actualMessage
        );

        logUtils.info(">>> PASSED TEST: Newsletter input successfully blocked invalid email syntax.");
    }
}