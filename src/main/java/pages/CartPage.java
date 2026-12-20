package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;
    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(xpath="//a[contains(text(),'Proceed To Checkout')]")
    WebElement proceedToCheckout;
    @FindBy(xpath = "//a[contains(text(),'Place Order')]")
    WebElement placeOrder;
    //methods
    public void proceedToCheckout(){
        //proceedToCheckout.click();
        wait.until(ExpectedConditions.visibilityOf(proceedToCheckout)).click();
    }
    public void placeOrder(){
        placeOrder.click();
    }
}
