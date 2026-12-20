package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.OrderPlacedPage;
import utils.Log;

public class OrderPlacedTest extends BaseTest {

    @Test
    public void testOrderPlaced() {
        Log.info("Step 1: Navigating from Home Page to Signup / Login Page");
        HomePage homePage = new HomePage(driver);
        homePage.click_on_signup_login_link();

        Log.info("Step 2: Login for Page testing - used default values from base class ");
        loginAsDefault();

        Log.info("Step 3: Download Invoice");
        OrderPlacedPage orderPlacedPage= new OrderPlacedPage(driver);
        orderPlacedPage.downloadInvoice();

        Log.info("Step 4: Click Continue button");
        orderPlacedPage.continueButton();

        Log.info("Step 5: Click Logout");
       // HomePage homePage= new HomePage(driver);
        homePage.click_on_logout();
        Log.info("Step 6: Logout Done - Process Completed");
    }
}
