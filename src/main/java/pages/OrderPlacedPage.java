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

@Slf4j
public class OrderPlacedPage {
    private WebDriver driver;
    private WebDriverWait wait;
    public OrderPlacedPage(WebDriver driver) {
        this.driver = driver;
        wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    //LOCATORS
    @FindBy(xpath="//a[contains(text(),'Download Invoice')]")
    WebElement downloadInvoice;
    @FindBy(xpath="//a[contains(text(),'Continue')]")
    WebElement continueButton;

    //METHODS
    public void downloadInvoice(){
        wait.until(ExpectedConditions.visibilityOf(downloadInvoice));
        // Scroll button into center of screen & click via JS to bypass bottom sticky ads
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", downloadInvoice);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", downloadInvoice);
    //downloadInvoice.click();
        log.info("Download Invoice Successfully");
    }
    public void continueButton(){
        continueButton.click();
        log.info("Continue button clicked");
        log.info("Whole Process Completed");
        System.out.println("Continue button clicked");
        System.out.println("Whole Process Completed");
    }
}
