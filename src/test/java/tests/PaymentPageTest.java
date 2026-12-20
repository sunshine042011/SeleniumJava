package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.PaymentPage;
import utils.Log;

public class PaymentPageTest extends BaseTest {
    @Test
    public void testPaymentPage(){
        Log.info("Step 1: Navigating from Home Page to Signup / Login Page");
        HomePage homePage = new HomePage(driver);
        homePage.click_on_signup_login_link();

        Log.info("Step 2: Login for Page testing - used default values from base class ");
        loginAsDefault();

        Log.info("Step 3: Fill Payment Page");
        PaymentPage paymentPage = new PaymentPage(driver);
        paymentPage.getPaymentDetails(
                "sam sharma",
                "345671020",
                "103",
                "12",
                "2040"
        );

        Log.info("Step 4: Confirm Payment Message");
        paymentPage.confirmOrderMessage();
        Log.info("Payment is Complete");
    }
}
