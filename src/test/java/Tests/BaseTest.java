package Tests;

import Drivers.driverFactory;
import Utilities.dataUtils;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    public static WebDriver driver;

    @BeforeSuite
    public void setUp() {
        String browserName = dataUtils.getPropertyValue("config.properties", "browser");
        String baseUrl = dataUtils.getPropertyValue("config.properties", "url");

        driver = driverFactory.createDriver(browserName);
        driver.manage().window().maximize();
        driver.get(baseUrl);
    }

    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}