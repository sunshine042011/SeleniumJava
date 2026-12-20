package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    protected WebDriver driver;
    //constructor -  u can keep it protected (sir)
    public HomePage(WebDriver driver) {

        this.driver = driver; //initialize
        PageFactory.initElements(driver, this);
    }
    // -------------LOCATORS----------------
    //locating Singup_link and storing it in a variable
   // By login_singup_link=(By.xpath("//a[contains(text(), 'Signup')]"));
        // also locator //a[@href="/login"]
    @FindBy(xpath = "//a[contains(text(),' Home')]" )
    WebElement home_link;

    @FindBy(xpath = "//a[contains(text(), 'Signup')]" )
    WebElement login_signup_link;

    @FindBy(xpath="//a[@href='/products']")
    WebElement products;

    @FindBy(xpath = "//a[contains(text(),' Cart')]")
    WebElement cart;

    @FindBy(xpath="//a[contains(text(),' Logout')]")
    WebElement logout;

    @FindBy(xpath="//a[contains(text(),' Test Cases')]")
    WebElement testcases;

    @FindBy(xpath="//a[contains(text(),' API Testing')]")
    WebElement apiTesting;
    @FindBy(xpath="//a[contains(text(),' Video Tutorials')]")
    WebElement videoTutorials;
    @FindBy(xpath="//a[contains(text(),' Contact us')]")
    WebElement contactUs;




    //----------------METHODS-------------------------------------
    // --- Actions Before Login / Registration ---

    public void verify_signuplink_visible(){
        //driver.findElement(login_singup_link).isDisplayed();
        // driver.findElement(login_singup_link).isEnabled();
        login_signup_link.isDisplayed();
        System.out.println("Signup link visible");
    }

    public void click_on_signup_login_link(){
       // driver.findElement(login_singup_link).click();
        login_signup_link.click();
    }
    // --- Actions After Login / Registration ---
    public void clickProducts(){

        products.click();
    }

    // Click on Cart
    public void clickCart(){
        cart.click();
    }

    // Logout
    public  void click_on_logout(){
        logout.click();
    }

    public void click_on_home_link(){
        home_link.click();
    }

    public void click_on_testcases(){
        testcases.click();
    }
    public void click_on_apiTesting(){
        apiTesting.click();
    }
    public void click_on_videoTutorials(){
        videoTutorials.click();
    }
    public void click_on_contactUs(){
        contactUs.click();
    }
}
