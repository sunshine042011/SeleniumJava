package tests;

import base.BaseTest;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import utils.Log;

import java.time.Duration;
import java.util.Objects;

public class CartPageTest extends BaseTest {
    @Test
    public void verifyCartPage() {
        Log.info("Step 1: Navigating from Home Page to Signup / Login Page");
        HomePage homePage = new HomePage(driver);
        homePage.click_on_signup_login_link();

        Log.info("Step 2: Login for Page testing - used default values from base class ");
        loginAsDefault();

        Log.info("Step 3: Verify Cart Link");
        WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
     //   Assert.assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("cart"), "Expected to open cart page!");
        // above line of code is auto suggested so used, to check cart link is there.

        Log.info("Step 4: Navigate to Cart page");
        homePage.clickCart();

        Log.info("Step 5: Click Proceed to Checkout button");
        CartPage cartPage = new CartPage(driver);
        cartPage.proceedToCheckout();

        Log.info("Step 6: Place Order button");
        cartPage.placeOrder();

    }

}
