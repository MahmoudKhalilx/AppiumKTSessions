import org.testng.Assert;
import org.testng.annotations.Test;

public class E2Etestcase
extends TestCase1
{

    @Test
    public void E2Etest() {
        Pages.LoginPage loginPage = new Pages.LoginPage(driver);
        loginPage.openMenu(driver)
                .navigateToLogin(driver)
                .enterUsername(driver, "bod@example.com")
                .enterPassword(driver, "10203040")
                .clickLoginButton(driver);

        Assert.assertTrue(loginPage.verifyLoginSuccess(driver),"Login failed - Products title not displayed");

        loginPage.openMenu(driver)
                .logout(driver)
                .confirmLogout(driver);

        Assert.assertTrue(loginPage.verifyLogoutSuccess(driver),"Login failed - Products title not displayed");

    }

}
