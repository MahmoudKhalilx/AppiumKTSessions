package Pages;

import Utilities.Utility;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    public LoginPage(AndroidDriver driver) {
        super(driver);
    }

    private final By MENU_ICON= AppiumBy.id("com.saucelabs.mydemoapp.android:id/menuIV");
    private final By Login_Link=AppiumBy.accessibilityId("Login Menu Item");

    private final By User_Name_Field = AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/nameET\")");

    private final By Password_Field = AppiumBy.xpath("//android.widget.EditText[@resource-id=\"com.saucelabs.mydemoapp.android:id/passwordET\"]");

    private final By Login_Button = AppiumBy.xpath("//android.widget.Button[@content-desc=\"Tap to login with given credentials\"]");

    private final By Products_Title = AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV");
    private final By Logout_Link=AppiumBy.accessibilityId("Logout Menu Item");
    private final By Logout_Confirm_Button=AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"android:id/button1\")");
    private final By Login_Title=AppiumBy.id("com.saucelabs.mydemoapp.android:id/loginTV");



    public LoginPage openMenu(AndroidDriver driver) {
        Utility.clickElement(driver, MENU_ICON,10);
        return this;
    }
    public LoginPage navigateToLogin(AndroidDriver driver) {
        Utility.clickElement(driver, Login_Link,10);
        return this;
    }

    public LoginPage enterUsername(AndroidDriver driver, String username) {
        Utility.sendKeys(driver, User_Name_Field, username,10);
        return this;
    }

    public LoginPage enterPassword(AndroidDriver driver, String password) {
        Utility.sendKeys(driver, Password_Field, password,10);
        return this;
    }

    public LoginPage clickLoginButton(AndroidDriver driver) {
        Utility.clickElement(driver, Login_Button,10);
        return this;
    }

    public boolean verifyLoginSuccess(AndroidDriver driver) {
        Utility.implicitlyWait(driver,10);
        return Utility.isDisplayed(driver, Products_Title,10);
    }
    public LoginPage logout(AndroidDriver driver) {
        Utility.clickElement(driver, Logout_Link,10);
        return this;
    }

    public LoginPage confirmLogout(AndroidDriver driver) {
        Utility.clickElement(driver, Logout_Confirm_Button,10);
        return this;
    }

    public boolean verifyLogoutSuccess(AndroidDriver driver) {
        return Utility.isDisplayed(driver, Login_Title,10);
    }










}
