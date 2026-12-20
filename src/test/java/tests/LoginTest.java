package tests;

import org.testng.annotations.Test;
import pages.*;
import utils.Log;
import base.BaseTest;

public class LoginTest extends BaseTest{

    @Test
    public void signupTest() {
        Log.info("Step 1: Navigating from Home Page to Login/Signup Page");
        HomePage homePage = new HomePage(driver);
        homePage.click_on_signup_login_link();

        Log.info("Step 2: Entering new user name and email in New User Signup");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.signUp("sam",uniqueEmail);
    }
    @Test
    public void loginTest() {
        Log.info("Step 1: Navigating from Home Page to Login/Signup Page");
        HomePage homePage = new HomePage(driver);
        homePage.click_on_signup_login_link();

        Log.info("Step 2: Entering email and password in Login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(testEmail,testPassword);
    }
}
