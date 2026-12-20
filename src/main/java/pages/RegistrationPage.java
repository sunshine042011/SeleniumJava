package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage {

    protected WebDriver driver;

    // 1. Removed 'void' so this acts as a proper constructor
    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // --- Initial Signup Form Elements ---
    @FindBy(name = "name") // Changed from "username" to "name"
    private WebElement nameField;

    @FindBy(xpath = "//input[@data-qa='signup-email']") // More specific than name="email" (which appears twice on the page)
    private WebElement emailField;

    @FindBy(xpath = "//button[text()='Signup']")
    private WebElement signupButton;

    // --- Account Information Form Elements ---
    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(name = "days")
    private WebElement daysDropdown;

    @FindBy(name = "months")
    private WebElement monthsDropdown;

    @FindBy(name = "years")
    private WebElement yearsDropdown;

    @FindBy(name = "first_name")
    private WebElement firstNameField;

    @FindBy(name = "last_name")
    private WebElement lastNameField;

    @FindBy(name = "address1")
    private WebElement addressField;

    @FindBy(name = "country")
    private WebElement countryDropdown;

    @FindBy(name = "state")
    private WebElement stateField;

    @FindBy(name = "city")
    private WebElement cityField;

    @FindBy(name = "zipcode")
    private WebElement zipcodeField;

    @FindBy(name = "mobile_number")
    private WebElement mobileNoField;

    @FindBy(xpath = "//button[contains(text(),'Create Account')]")
    private WebElement createAccountButton;

    // --- Page Actions ---


    //this function fills the data into all the fields
    public void fillAccountInfoForm(
            String password, String firstName, String lastName,String address,
            String day, String month, String year,
            String country, String state, String city,
            String zip, String mobileNo) {

        passwordField.sendKeys(password);

        // Use Select class for <select> dropdowns
        new Select(daysDropdown).selectByVisibleText(day);
        new Select(monthsDropdown).selectByVisibleText(month);
        new Select(yearsDropdown).selectByVisibleText(year);

        firstNameField.sendKeys(firstName);
        lastNameField.sendKeys(lastName);
        addressField.sendKeys(address);
        new Select(countryDropdown).selectByVisibleText(country);

        stateField.sendKeys(state);
        cityField.sendKeys(city);
        zipcodeField.sendKeys(zip);
        mobileNoField.sendKeys(mobileNo);

        createAccountButton.click();
    }

}