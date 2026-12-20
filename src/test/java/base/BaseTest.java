package base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;
import pages.LoginPage;
import utils.Log;

public class BaseTest {

    // Must be static so all test classes share the exact same browser session
    protected static WebDriver driver;

    public WebDriver getDriver() {
        return driver;
    }

    @BeforeMethod
    public void setup() {
        //log entry
        Log.info("Launching Chrome for entire Suite");
        //Creates a configuration object to pass custom settings/flags to Chrome before it opens.
        ChromeOptions options = new ChromeOptions();
        //Tells Chrome to launch directly in full-screen/maximized mode.
        // (This avoids calling driver.manage().window().maximize() after launch, which previously triggered a Runtime.evaluate error on Chrome 160 in your run.)
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        //Sets a default safety net: whenever Selenium tries to find an element on a page,
        // it will wait up to 10 seconds for that element to appear in the DOM before throwing a NoSuchElementException.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://automationexercise.com/");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            Log.info("Closing Chrome after entire Suite");
            driver.quit();
        }
    }
        // to be used in whole project
    protected static final String testEmail="ref21mail@gmail.com";
    protected static final String testPassword ="Password@123";
    protected static final String uniqueEmail = "sam" + System.currentTimeMillis() + "@gmail.com";

    public void loginAsDefault(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(testEmail,testPassword);
    }
    /* NOTE:
    protected — Lets all test classes that extend BaseTest (like loginTest, CartPageTest, EndToEndOrderTest) use TEST_EMAIL directly, even though they are in a different package (tests vs. base), while keeping it hidden from unrelated classes.
static — Creates only one single shared copy of TEST_EMAIL in memory for the entire framework, instead of making a duplicate copy every time a new test class opens a browser.
final — Turns it into a constant so no test can accidentally overwrite or change the email address while the suite is running.

Together, protected static final is the standard Java way to say: "This is a read-only constant in BaseTest that every test class can safely reuse."

     */
}