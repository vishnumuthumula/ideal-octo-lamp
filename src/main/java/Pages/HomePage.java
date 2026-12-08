package Pages;

import Utils.CommonUtils;
import Utils.ElementUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.PageFactoryFinder;

public class HomePage {
    WebDriver driver;
    private ElementUtils elementUtils;

    public HomePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
        elementUtils = new ElementUtils(driver);
    }

    @FindBy(xpath = "//span[text()='My Account']")
    private WebElement myAccountDropDown;

    @FindBy(linkText = "Login")
    private WebElement myAcc_LoginButton;

    @FindBy(xpath = "//a[text()='Register']")
    private WebElement myAcc_RegisterButton;

    @FindBy(xpath = "//input[@name = 'search']")
    private WebElement searchBox;

    @FindBy(xpath = "//div[@id = 'search']/descendant::button")
    private WebElement searchButton;

    public void clickOnMyAccountDropDown(){

        elementUtils.clickOnWebElement(myAccountDropDown,CommonUtils.EXPLICIT_WAIT_TIME);
    }

    public LoginPage clickOnMyAcc_LoginButton(){
        elementUtils.clickOnWebElement(myAcc_LoginButton,CommonUtils.EXPLICIT_WAIT_TIME);
        return new LoginPage(driver);
    }

    public RegisterAccountPage clickOnMyAcc_RegisterButton(){
        elementUtils.clickOnWebElement(myAcc_RegisterButton,CommonUtils.EXPLICIT_WAIT_TIME);
        return new RegisterAccountPage(driver);
    }

    public void enterProductDetailsIntoSearchBox(String product){
        elementUtils.typeTextIntoWebElement(searchBox,product,CommonUtils.EXPLICIT_WAIT_TIME);
        //searchBox.sendKeys(product);
    }

    public SearchResultsPage clickOnSearchButton(){

        elementUtils.clickOnWebElement(searchButton,CommonUtils.EXPLICIT_WAIT_TIME);
        //searchButton.click();
        return new SearchResultsPage(driver);
    }
}
