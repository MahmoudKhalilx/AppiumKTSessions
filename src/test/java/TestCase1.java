import Utilities.Utility;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;


public class TestCase1 {
    protected AndroidDriver driver;

    @BeforeMethod
    public void setup() throws MalformedURLException {
        UiAutomator2Options options=new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setApp("C:\\Users\\mahmo\\Downloads\\mda-2.2.0-25.apk");
        options.setAutomationName("UiAutomator2");
        driver=new AndroidDriver(new URL("http://127.0.0.1:4723"),options);
        Utility.implicitlyWait(driver,10);
    }

    @Test
    public void sampleTest() throws InterruptedException {
        Thread.sleep(5000);
    driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/menuIV")).click();
    Thread.sleep(5000);
    driver.findElement(AppiumBy.accessibilityId("Login Menu Item")).click();
        Thread.sleep(5000);


        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/nameET\")")).clear();
        Thread.sleep(5000);

        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/nameET\")")).sendKeys("bod@example.com");
        Thread.sleep(5000);

        driver.findElement(AppiumBy.xpath("//android.widget.EditText[@resource-id=\"com.saucelabs.mydemoapp.android:id/passwordET\"]")).clear();
        Thread.sleep(5000);

        driver.findElement(AppiumBy.xpath("//android.widget.EditText[@resource-id=\"com.saucelabs.mydemoapp.android:id/passwordET\"]")).sendKeys("10203040");

        Thread.sleep(5000);

        driver.findElement(AppiumBy.xpath("//android.widget.Button[@content-desc=\"Tap to login with given credentials\"]")).click();
        Thread.sleep(5000);

        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/menuIV")).click();
        Thread.sleep(5000);

        driver.findElement(AppiumBy.accessibilityId("Logout Menu Item")).click();
        Thread.sleep(5000);
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"android:id/button1\")")).click();
        Thread.sleep(5000);


    }



    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
