package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.AccountCreatedPage;
import pages.HomePage;
import pages.LoginPage;
import pages.RegistrationPage;
import utils.Log;

public class RegistrationTest extends BaseTest {

    @Test
    public void NewUserRegistration() throws InterruptedException {
        Log.info("Step 1: Navigating from Home Page to Signup / Login Page");
        HomePage homePage = new HomePage(driver);
        homePage.click_on_signup_login_link();

        Log.info("Step 2: Entering initial Name and unique Email on Login/Signup Page");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.signUp("sam", uniqueEmail);

        Log.info("Step 3: Filling out Account & Address Information on Registration Page");
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.fillAccountInfoForm(
                "Password@123",
                "Sam", "Sharma", "Sector 18, Street 4",
                "12", "January", "2000",
                "India", "Delhi", "Noida", "201301", "7979898989"
        );
// YOU CAN LATER ON CREATE SEPERATE ACCOUNT CREATED TEST PAGE & MOVE BELOW CODE TO THAT PAGE
        Log.info("Step 4: Verifying Account Created confirmation and clicking Continue");
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        accountCreatedPage.verifyAccountCreated();
        Thread.sleep(1000);
        accountCreatedPage.clickContinueButton();
        Thread.sleep(2000);
        accountCreatedPage.confirmLogin();
    }
}