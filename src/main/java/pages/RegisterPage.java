package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

    protected WebDriver driver;



    public void RegistrationPage(WebDriver driver){

        this.driver=driver;
        PageFactory.initElements(driver,this);
    }


    @FindBy(name="username")
    WebElement name_field;

//          By name_field=By.name("name");
//
//          By email_field=By.name("email");

    //By signup_button=By.xpath("//button[text()='Signup']");
    // By passowrd_field=By.name("password");
//    By firstname_field=By.name("first_name");
    @FindBy(xpath = "//button[text()='Signup']")
    WebElement signup_button;
    @FindBy(name = "password")
    WebElement password_field;

    @FindBy(name = "first_name")
    WebElement firstname_field;

    @FindBy(name = "days")
    WebElement Days;

    @FindBy(name = "months")
    WebElement months;

    @FindBy(name = "year")
    WebElement year;

    @FindBy(name = "zipcode")
    WebElement Zipcode;

    @FindBy(name = "last_name")
    WebElement last_name;

    @FindBy(name = "state")
    WebElement state;

    @FindBy(name = "city")
    WebElement city;

    @FindBy(name = "mobile_number")
    WebElement mobileno;

    @FindBy(name = "country")
    WebElement country;

    //@FindBy(tagName = "button")
   // WebElement createbutton;
    @FindBy(name="email")
    WebElement email_field;

    @FindBy(xpath = "//button[ contains(text(),\"Create Account\")]")
    WebElement createAccount;



    public  void fill_newuser_signup_details(String name,String email){

        name_field.sendKeys(name);
        email_field.sendKeys(email);
        signup_button.click();



    }

    public  void fill_account_info_form(
            String pas,String firstname,

            String lastname,String day,
            String month,String dyear,
            String country,String bstate,String zip,String
                    mobno,String cityname){


        password_field.sendKeys(pas);
        firstname_field.sendKeys(firstname);
        Days.sendKeys(day);
        months.sendKeys(month);
        year.sendKeys(dyear);
        last_name.sendKeys(lastname);
        city.sendKeys(cityname);
        Zipcode.sendKeys(zip);
        Days.sendKeys(day);
        Days.sendKeys(day);
        state.sendKeys(bstate);
        //createbutton.click();
        createAccount.click();
    }

    public void user_registration(String pas, String firstname,
                                  String lastname, String day,
                                  String month, String dyear,
                                  String country, String bstate, String zip, String
                                             mobno, String cityname, String name, String email) {

        this.fill_newuser_signup_details(name, email);

        this.fill_account_info_form(firstname,lastname,day,month,dyear,country,bstate,zip,pas,mobno,email);


    }

}