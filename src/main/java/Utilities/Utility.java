package Utilities;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Utility {


    //--- Wait Utilities Methods ---//
    public static void implicitlyWait(AndroidDriver driver, int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }


    public static WebElement waitVisible(AndroidDriver driver, By locator, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitClickable(AndroidDriver driver, By locator, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }
    public static void waitPresence(AndroidDriver driver, By locator, int seconds) {
        new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }


    //--- Basic Element Utilities Methods ---//
    public static WebElement findWebelement(WebDriver driver, By locator) {
        return driver.findElement(locator);
    }


    public static void clickElement(AndroidDriver driver, By locator, int seconds) {
        waitClickable(driver, locator, seconds).click();
    }
    public static void sendKeys(AndroidDriver driver, By locator, String text, int seconds) {
        WebElement element = waitVisible(driver, locator, seconds);
        element.clear();
        element.sendKeys(text);
    }

    public static void clearElement(AndroidDriver driver, By locator, int seconds) {
        WebElement element = waitVisible(driver, locator, seconds);
        element.clear();
    }

    public static String getText(AndroidDriver driver, By locator, int seconds) {
        WebElement element = waitVisible(driver, locator, seconds);
        return element.getText();
    }

    public static boolean isDisplayed(AndroidDriver driver, By locator, int seconds) {
        try {
            WebElement element = waitVisible(driver, locator, seconds);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public static void scrollToText(AndroidDriver driver, String text) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"" + text + "\"));"));
    }



    //--- Additional List Utilities Methods ---//
    public static List<WebElement> findAllElements(AndroidDriver driver, AppiumBy locator) {
        return driver.findElements(locator);
    }


    public static void clickByText(AndroidDriver driver, AppiumBy listLocator, String text) {

        List<WebElement> elements = Utility.findAllElements(driver, listLocator);
        for (WebElement el : elements) {
            if (el.getText().equalsIgnoreCase(text)) {
                el.click();
                return;
            }
        }
        throw new RuntimeException("Text not found in list: " + text);
    }







}
