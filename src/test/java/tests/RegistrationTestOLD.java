//package tests;
//
//import java.time.Duration;
//
//import lombok.extern.slf4j.Slf4j;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import pages.*;
//
//@Slf4j
//public class RegistrationTestOLD {
//
//    public static void main(String[] args) throws InterruptedException {
//        // 1. Launch web browser
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//
//        // Wait for elements to load during page transitions
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//        driver.get("https://automationexercise.com/login");
//
//        // 2. Create object of RegistrationPage
//        RegistrationPage registrationPage = new RegistrationPage(driver);
//
//        // 3. Complete full user registration in one call
//        // Note: Use a unique email each time you run the test, or the site will show "Email Address already exist!"
//        registrationPage.userRegistration(
//                "sam",                  // name (initial signup)
//                "ref21mail@gmail.com",   // email (initial signup)
//                "Password@123",           // password
//                "Sam",                    // firstName
//                "Sharma",                 // lastName
//                "House no 86 Sector 19",   //address
//                "12",                     // day (must match dropdown text)
//                "January",                // month (must match full month name in dropdown)
//                "2000",                   // year
//                "India",                  // country (must match exact case in dropdown)
//                "Delhi",                  // state
//                "Noida",                  // city
//                "201301",                 // zip
//                "7979898989"              // mobileNo
//        );
//
//        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
//        accountCreatedPage.verifyAccountCreated();
//        Thread.sleep(1000);
//        accountCreatedPage.clickContinueButton();
////        Thread.sleep(2000);
//        accountCreatedPage.confirmLogin();
//
//        HomePage hp = new HomePage(driver);
//        hp.clickProducts();
//        //create object
//        ProductPage pg=new ProductPage(driver);
//        pg.searchProduct("tshirt");
//        pg.viewProduct();
//        pg.addToCart();
//        pg.continueShopping();
//
//        //to go to cart page click on cart tab
//        hp.clickCart();
//
//        CartPage cartPage = new CartPage(driver);
//        cartPage.proceedToCheckout();
//        cartPage.placeOrder();
//
//        PaymentPage paymentPage = new PaymentPage(driver);
//        paymentPage.getPaymentDetails(
//                "sam sharma",
//                "345671020",
//                "103",
//                "12",
//                "2040"
//        );
//       // paymentPage.confirmOrderMessage();
//        log.info("Payment is Complete");
//        OrderPlacedPage orderPlacedPage = new OrderPlacedPage(driver);
//        orderPlacedPage.downloadInvoice();
//        orderPlacedPage.continueButton();
//
//        // Optional: Close browser after execution
//        // driver.quit();
//    }
//}