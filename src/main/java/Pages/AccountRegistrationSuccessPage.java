package Pages;

import Utils.CommonUtils;
import Utils.ElementUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountRegistrationSuccessPage {
    WebDriver driver;
    private ElementUtils elementUtils;
    public AccountRegistrationSuccessPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
        elementUtils = new ElementUtils(driver);

    }

    @FindBy(xpath = "//div[@id='content']/h1")
    private WebElement actualAccountCreationText;

    public String actualAccountCreationTextMsg(){

        return elementUtils.getTextForElement(actualAccountCreationText, CommonUtils.EXPLICIT_WAIT_TIME);
        //return  actualAccountCreationText.getText();
    }

}
