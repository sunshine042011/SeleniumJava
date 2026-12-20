package tests;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.Log;

import java.time.Duration;

public class ProductPageTest extends BaseTest {

    @Test
    public void verifySearchViewAndAddProductToCart() {
        Log.info("Step 1: Navigating from Home Page to Signup / Login Page");
        HomePage homePage = new HomePage(driver);
        homePage.click_on_signup_login_link();

        Log.info("Step 2: Login for Page testing - used default values from base class ");
        loginAsDefault();

        Log.info("Step 3: Navigating from Home Page to Products Page After Login");
        HomePage hp = new HomePage(driver);
        hp.clickProducts();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Assert.assertTrue(wait.until(ExpectedConditions.urlContains("/products")),
                "Expected to navigate to /products page!");

        Log.info("Step 4: Searching for 'tshirt' on Product Page");
        ProductPage pg = new ProductPage(driver);
        pg.searchProduct("tshirt");

        Log.info("Step 5: Viewing first searched product details");
        pg.viewProduct();
        Assert.assertTrue(wait.until(ExpectedConditions.urlContains("/product_details")),
                "Expected to open product details page!");

        Log.info("Step 6: Adding product to cart and clicking Continue Shopping");
        pg.addToCart();
        pg.continueShopping();
        homePage.clickCart();
        Log.info("Step 7: Test Cart Page Functionality");
        CartPage cartPage = new CartPage(driver);
        cartPage.proceedToCheckout();
        cartPage.placeOrder();

        Log.info("Step 8: Test Payment Page Functionality");
        PaymentPage paymentPage = new PaymentPage(driver);
        paymentPage.getPaymentDetails(
                "sam sharma",
                "345671020",
                "103",
                "12",
                "2040"
        );
        paymentPage.confirmOrderMessage();
        Log.info("Step 8: Test Order Page Functionality");
        OrderPlacedPage orderPlacedPage = new OrderPlacedPage(driver);
        orderPlacedPage.downloadInvoice();
        orderPlacedPage.continueButton();
        Log.info("Step 9: All Tests Passed!!");
    }
}