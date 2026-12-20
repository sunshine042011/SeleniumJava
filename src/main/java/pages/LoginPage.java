package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    private WebDriver driver;
    //constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        //this method will create Web elements
        PageFactory.initElements(driver, this);
    }

    //identify web elements (Locators)
    //Sign Up Locators
    @FindBy(name="name") WebElement username;
    @FindBy(xpath="//input[@data-qa=\"signup-email\"]") WebElement sign_up_email;
    @FindBy(xpath="//button[text()='Signup']")  WebElement signup;

    //Login Locators
    @FindBy(xpath="//input[@data-qa=\"login-email\"]") WebElement login_email;
    @FindBy(name ="password") WebElement password;
    @FindBy(xpath="//button[contains(text(),'Login')]")  WebElement login_button;

//    // 3 seperate methods for testing
//    public void enterusername(String usr){
//
//        username.sendKeys(usr);
//    }
//    public void enteremail(String em){
//
//        sign_up_email.sendKeys(em);
//    }
//    public void clicksignup(){
//
//        signup.click();
//    }

    // one single method for LOGIN for easy usage across whole build
    public void login(String email, String pass){
        login_email.sendKeys(email);
        password.sendKeys(pass);
        login_button.click();
    }
    // one single method for SIGNUP for easy usage across whole build
    public void signUp(String name, String signUpEmail){
        username.sendKeys(name);
        sign_up_email.sendKeys(signUpEmail);
        signup.click();
    }
}
