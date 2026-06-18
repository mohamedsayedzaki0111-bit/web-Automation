package Utilities;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class utility {

    private static final Duration TIMEOUT = Duration.ofSeconds(10);
    private static final Duration POLLING = Duration.ofMillis(500);


    private static FluentWait<WebDriver> getFluentWait(WebDriver driver) {
        return new FluentWait<>(driver)
                .withTimeout(TIMEOUT)
                .pollingEvery(POLLING)
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .ignoring(ElementNotInteractableException.class)
                .ignoring(ElementClickInterceptedException.class);
    }


    private static WebElement getReadyElement(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        new Actions(driver)
                .scrollToElement(element)
                .perform();
        return element;
    }


    public static void clicking(WebDriver driver, By locator) {
        getFluentWait(driver).until(d -> {
            try {
                getReadyElement(d, locator).click();
                return true;
            } catch (ElementNotInteractableException e) {

                return false;
            }
        });
    }

    public static void sendData(WebDriver driver, By locator, String text) {
        getFluentWait(driver).until(d -> {
            try {
                WebElement element = getReadyElement(d, locator);
                element.clear();
                element.sendKeys(text);
                return true;
            } catch (InvalidElementStateException e) {
                return false;
            }
        });
    }

    public static String getText(WebDriver driver, By locator) {
        try {
            return getFluentWait(driver).until(d -> {
                WebElement element = getReadyElement(d, locator);
                String text = element.getText();

                if (!text.isBlank()) {
                    return text.strip();
                }
                return null;
            });
        } catch (TimeoutException e) {
            return "";
        }
    }

    public static List<String> getAllTexts(WebDriver driver, By locator) {
        try {
            return getFluentWait(driver).until(d -> {
                List<WebElement> elements = d.findElements(locator);
                if (elements.isEmpty()) {
                    return null;
                }

                List<String> texts = new ArrayList<>();
                for (WebElement element : elements) {
                    String text = element.getText();
                    texts.add(text.strip());
                }
                return texts;
            });
        } catch (TimeoutException e) {
            return new ArrayList<>();
        }
    }


    public static boolean isDisplayed(WebDriver driver, By locator) {

        return getFluentWait(driver).until(d -> {
            try {
                return d.findElement(locator).isDisplayed();
            } catch (NoSuchElementException e) {
                return false;
            }
        });
    }

    public static void clearData(WebDriver driver, By locator) {
        getFluentWait(driver).until(d -> {
            try {
                getReadyElement(d, locator).clear();
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    public static void selectByVisibleText(WebDriver driver, By locator, String text) {

        Select select = new Select(getReadyElement(driver, locator));
        select.selectByVisibleText(text);
    }
}