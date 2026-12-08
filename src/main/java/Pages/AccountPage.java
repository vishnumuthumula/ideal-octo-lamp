package Pages;

import Utils.CommonUtils;
import Utils.ElementUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountPage {
    WebDriver driver;
    private ElementUtils elementUtils;

    public AccountPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
        elementUtils = new ElementUtils(driver);
    }

    @FindBy(linkText = "Edit your account information")
    WebElement editYourAccountInformationOption;

    public boolean  isDisplayed_EditYourAccountInformationOption(){

        return elementUtils.displayStatusOfWebElement(editYourAccountInformationOption, CommonUtils.EXPLICIT_WAIT_TIME);
        //return editYourAccountInformationOption.isDisplayed();
    }

}
