package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import java.util.List;

public class TestOtomasyonuPage {

    public TestOtomasyonuPage(){
        PageFactory.initElements(Driver.getDriver(),this);
    }



    @FindBy (id="global-search")
    public WebElement searchBox;

   @FindBy (xpath = "//*[@*='prod-img']")
    public List<WebElement> foundedProductElementList;

    @FindBy(xpath = "//div[@class=' heading-sm mb-4']")
    public WebElement firstProductNameElement;


    @FindBy(xpath = "(//span[.='Account'])[1]")
    public WebElement accountLink;

    @FindBy(xpath = "//input[@id='email']")
    public WebElement loginPageEmailButton;

    @FindBy(xpath = "//input[@id='password']")
    public WebElement loginPagePasswordButton;

    @FindBy(id = "submitlogin")
    public WebElement loginPageSubmitButton;

    @FindBy(xpath = "//span[.='Logout']")
    public WebElement logoutButton;

    @FindBy (xpath = "//*[@onclick='jsAlert()']")
    public WebElement loginPageAlert;

    @FindBy (xpath = "//*[@class='add-to-cart']")
    public WebElement addToCartButton;

    @FindBy (xpath = "(//span[.='Your Cart'])[1]")
    public WebElement yourCardButton;

    @FindBy (xpath = "//*[@class='product-title text-center']")
    public WebElement productInCart;

    @FindBy(xpath = "//*[@*='product-count-text']")
    public WebElement productNumSearchResult;



















}
