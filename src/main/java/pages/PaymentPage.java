package pages;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Slf4j
public class PaymentPage {
    private WebDriver driver;
    private WebDriverWait wait;
    public PaymentPage(WebDriver driver) {
        this.driver = driver;
        wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    //Locators
    @FindBy(name = "name_on_card")
    WebElement nameOnCard;
    @FindBy(name = "card_number")
    WebElement cardNumber;
    @FindBy(name = "cvc")
    WebElement cvc;
    @FindBy(name="expiry_month")
    WebElement expirationMonth;
    @FindBy(name="expiry_year")
    WebElement expirationYear;
    @FindBy(xpath = "//button[contains(text(),'Pay and Confirm Order')]")
    WebElement confirmOrderButton;
    @FindBy(xpath = "//div[contains(normalize-space(text()),'Your order has been placed successfully!')]")
    WebElement confirmMessage;
    //Methods
    public void getPaymentDetails(
            String name,String cNumber,String cvcCode,
            String eMonth,String eYear)
    {
        nameOnCard.sendKeys(name);
        cardNumber.sendKeys(cNumber);
        cvc.sendKeys(cvcCode);
        expirationMonth.sendKeys(eMonth);
        expirationYear.sendKeys(eYear);
        //confirmOrderButton.click();
        // Scroll button into center of screen & click via JS to bypass bottom sticky ads
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", confirmOrderButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", confirmOrderButton);
        log.info("Payment details entered");
    }
    public void confirmOrderMessage()
        {
            wait.until(ExpectedConditions.urlContains("/payment_done"));
        }


}
