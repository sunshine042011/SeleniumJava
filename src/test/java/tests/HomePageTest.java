package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import utils.Log;

import java.util.Objects;

public class HomePageTest extends BaseTest {

    @Test
    public void verifySignupLinkAndNavigate() {
        Log.info("Initializing HomePage");
        // Uses the inherited `driver` from BaseTest (do NOT re-declare WebDriver driver here)
        HomePage homePage = new HomePage(driver);

        Log.info("Verifying Signup / Login link is visible on Home Page");
        homePage.verify_signuplink_visible();

        Log.info("Clicking Signup / Login link");
        homePage.click_on_signup_login_link();

        Assert.assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("/login"),
                "Expected to navigate to /login page after clicking Signup/Login link");
        Log.info("Successfully navigated to Signup / Login page");
    }
}