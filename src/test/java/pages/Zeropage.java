package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class Zeropage {

    public Zeropage (){

        PageFactory.initElements(Driver.getDriver(),this);

    }

@FindBy (xpath = "//*[@id='signin_button']")
    public WebElement mainPageSignInButton;

@FindBy (xpath = "//*[@id='user_login']")
    public WebElement userNameButton;


@FindBy (xpath = "//*[@id='user_password']")
    public WebElement userPasswordButton;

@FindBy (xpath = "//*[@class='btn btn-primary']")
    public WebElement signInButton;

@FindBy (xpath = "(//*[@class='dropdown-toggle'])[2]")
    public WebElement userNameText;

@FindBy(id = "onlineBankingMenu")
    public WebElement onlineBankingMenu;

@FindBy (xpath = "//*[@id='pay_bills_link']")
    public WebElement payBillsButton;

@FindBy (xpath = "//a[.='Purchase Foreign Currency']")
    public WebElement purchaseForeignCurrency;

@FindBy (xpath = "//*[@id='pc_currency']")
    public WebElement currencyDdm;

@FindBy (xpath = "(//*[@class='dropdown-toggle'])[1]")
    public WebElement settings;














}
