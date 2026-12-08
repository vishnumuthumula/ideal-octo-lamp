package Pages;

import Utils.CommonUtils;
import Utils.ElementUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.html5.SessionStorage;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;
    private ElementUtils elementUtils;
    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
        elementUtils = new ElementUtils(driver);
    }

    @FindBy(xpath = "//input[@id='input-email']")
    private WebElement emailAddressField;

    @FindBy(id = "input-password")
    private WebElement passWordFiled;

    @FindBy(xpath = "//input[@value='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//div[contains(@class,\"alert-danger\")]")
    private WebElement invalidEmailOrPassword;

    public void enterEmailAddress(String emailAddress)
    {
        elementUtils.typeTextIntoWebElement(emailAddressField,emailAddress, CommonUtils.EXPLICIT_WAIT_TIME);
        //emailAddressField.sendKeys(emailAddress);
    }

    public void enterPassWord(String passWord){

        elementUtils.typeTextIntoWebElement(passWordFiled,passWord,CommonUtils.EXPLICIT_WAIT_TIME);
        //passWordFiled.sendKeys(passWord);
    }

    public AccountPage clickLoginButton(){
        elementUtils.clickOnWebElement(loginButton,CommonUtils.EXPLICIT_WAIT_TIME);
          //loginButton.click();
          return new AccountPage(driver);
    }

    public String warningInvalidEmailOrPassword(){

        return elementUtils.getTextForElement(invalidEmailOrPassword,CommonUtils.EXPLICIT_WAIT_TIME);
       // return invalidEmailOrPassword.getText();
    }

}
