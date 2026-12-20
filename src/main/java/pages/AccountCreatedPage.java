package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class AccountCreatedPage {
    WebDriver driver;
    WebDriverWait wait;
    public AccountCreatedPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "//h2[@data-qa=\"account-created\"]")
    WebElement verifyAccCreated;
    @FindBy(xpath = "//a[@data-qa=\"continue-button\"]")
    //@FindBy(xpath = "//a[ contains(text(),\"Continue\")]")
    WebElement continueButton;
    @FindBy(xpath = "//a[ contains(text(),\"Logged\")]")
    WebElement loggedinas;

    public void verifyAccountCreated(){

        assertTrue(verifyAccCreated.isDisplayed());
        System.out.println(verifyAccCreated.getText());
    }
    public void clickContinueButton()
    {
        continueButton.click();
        // If a Google Vignette ad blocks navigation after clicking Continue, load the home page directly
//        if (driver.getCurrentUrl().contains("google_vignette") || driver.getCurrentUrl().contains("account_created")) {
//            driver.get("https://automationexercise.com/");
//        }
    }
    public void confirmLogin()
    {
        wait.until(ExpectedConditions.visibilityOf(loggedinas));
        assertTrue(loggedinas.isDisplayed());
        System.out.println(loggedinas.getText());
    }
}