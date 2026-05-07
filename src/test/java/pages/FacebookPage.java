package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class FacebookPage {



    public FacebookPage (){

       PageFactory.initElements(Driver.getDriver(),this);
    }


    @FindBy (xpath = "//*[@id='email']")

    public WebElement loginEmailBox;

    @FindBy (xpath = "//*[@id='pass']")
    public WebElement LoginPasswordBox;

    @FindBy (xpath = "//button[@*='royal-login-button']")

    public WebElement LoginPageLoginButton;



}
