package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage
{
    WebDriver driver;
    WebDriverWait wait;
    public ProductPage(WebDriver driver)
    {
        this.driver = driver;
        wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    //LOCATORS

    @FindBy(xpath="//input[@name=\"search\"]")
    WebElement search;
    @FindBy(xpath="//i[@class=\"fa fa-search\"]")
    WebElement search_icon;

    @FindBy(xpath ="(//a[contains(text(),'View Product')])[1]")
    WebElement view_product;
    @FindBy(xpath="//button[contains(normalize-space(.),'Add to cart')]")
    WebElement add_cart;
    @FindBy(xpath="//button[contains(text(),'Continue Shopping')]")
    WebElement continue_shopping;
    //Methods
    public void searchProduct(String product_name)
    {
        search.clear();
       // search.sendKeys("tshirt");
        search.sendKeys(product_name);
        search_icon.click();
    }
    public void viewProduct(){
        view_product.click();
    }
    public  void addToCart()
    {
        wait.until(ExpectedConditions.elementToBeClickable(add_cart)).click();
    }
    public void continueShopping(){
        wait.until(ExpectedConditions.elementToBeClickable(continue_shopping)).click();
    }

}
