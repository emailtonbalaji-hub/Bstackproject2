package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void TC01_verifyLoginByLogoutText() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");

        // ✅ VERIFY LOGIN USING LOGOUT TEXT
        Assert.assertTrue(
                loginPage.isLogoutVisible(),
                "Login failed: Logout text not visible"
        );
    }
    @Test
    public void TC02_loginWithInvalidUsername() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invalidUser", "testingisfun99");

        Assert.assertEquals(
                loginPage.getLoginErrorMessage(),
                "Invalid Username"
        );
    }


    @Test
    public void TC04_loginWithInvalidPassword() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "wrongPassword");

        Assert.assertEquals(
                loginPage.getLoginErrorMessage(),
                "Invalid Password"
        );
    }



    @Test
    public void TC03_loginWithEmptyCredentials() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");

        Assert.assertEquals(
                loginPage.getLoginErrorMessage(),
                "Invalid Username"
        );
    }


}

