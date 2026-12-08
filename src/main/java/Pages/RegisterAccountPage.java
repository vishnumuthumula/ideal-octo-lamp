package Pages;

import Utils.CommonUtils;
import Utils.ElementUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterAccountPage {
    WebDriver driver;
    private ElementUtils elementUtils;
    public RegisterAccountPage(WebDriver driver){
        this.driver = driver;
        elementUtils = new ElementUtils(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "firstname")
    private WebElement firstName;

    @FindBy(name = "lastname")
    private WebElement lastName;

    @FindBy(name = "email")
    private WebElement email;

    @FindBy(id = "input-telephone")
    private WebElement telePhone;

    @FindBy(id = "input-password")
    private WebElement passWord;

    @FindBy(id = "input-confirm")
    private WebElement confirmPassord;

    @FindBy(xpath = "//input[@type='checkbox']")
    private WebElement privayPolicyCheckBox;

    @FindBy(xpath = "//input[@type='submit']")
    private WebElement submitButton;

    @FindBy(xpath = "//input[@name='newsletter'][@value='1']")
    private WebElement newsLetter;

    @FindBy(xpath = "//div[@class=\"alert alert-danger alert-dismissible\"]")
    private WebElement privacyPolicyWarning;

    @FindBy(xpath = "(//div[@class=\"text-danger\"])[1]")
    private WebElement firstNameWarning;

    @FindBy(xpath ="(//div[@class=\"text-danger\"])[2]" )
    private WebElement lastNameWarning;

    @FindBy(xpath ="(//div[@class=\"text-danger\"])[3]" )
    private WebElement emailWarning;

    @FindBy(xpath ="(//div[@class=\"text-danger\"])[4]" )
    private WebElement telephoneWarning;

    @FindBy(xpath ="(//div[@class=\"text-danger\"])[5]" )
    private WebElement passwordWarning;

    @FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible']")
    private WebElement existingEmailWarning;



    public void enterFirstName(String firstname){

        elementUtils.typeTextIntoWebElement(firstName, firstname, CommonUtils.EXPLICIT_WAIT_TIME);
        //firstName.sendKeys(firstname);

    }

    public void enterLastName(String lastname){

        elementUtils.typeTextIntoWebElement(lastName, lastname,CommonUtils.EXPLICIT_WAIT_TIME);
        //lastName.sendKeys(lastname);
    }

    public void enterEmail(String Email){

        elementUtils.typeTextIntoWebElement(email,Email,CommonUtils.EXPLICIT_WAIT_TIME);
        //email.sendKeys(Email);
    }


    public void enterTelePhone(String Telephone){
        elementUtils.typeTextIntoWebElement(telePhone,Telephone, CommonUtils.EXPLICIT_WAIT_TIME);
        //telePhone.sendKeys(Telephone);
    }


    public void enterPassword(String Password){

        elementUtils.typeTextIntoWebElement(passWord,Password, CommonUtils.EXPLICIT_WAIT_TIME);
        //passWord.sendKeys(Password);
    }

    public void confirmPassword(String Password){

        elementUtils.typeTextIntoWebElement(confirmPassord,Password, CommonUtils.EXPLICIT_WAIT_TIME);
        //confirmPassord.sendKeys(Password);
    }

    public void clickPrivacyPolicyCheckBox(){

        elementUtils.clickOnWebElement(privayPolicyCheckBox,CommonUtils.EXPLICIT_WAIT_TIME);
        //privayPolicyCheckBox.click();
    }

    public AccountRegistrationSuccessPage clickOnSubmitButton(){

        elementUtils.clickOnWebElement(submitButton,CommonUtils.EXPLICIT_WAIT_TIME);
        //submitButton.click();
        return new AccountRegistrationSuccessPage(driver);
    }

    public void subscribeForNewsLetter(){

        elementUtils.clickOnWebElement(newsLetter,CommonUtils.EXPLICIT_WAIT_TIME);
        newsLetter.click();
    }

    public String getPrivacyPolicyWarning(){

        return elementUtils.getTextForElement(privacyPolicyWarning,CommonUtils.EXPLICIT_WAIT_TIME);
        // return privacyPolicyWarning.getText();

    }

    public String getFirstNameWarning(){

        return elementUtils.getTextForElement(firstNameWarning,CommonUtils.EXPLICIT_WAIT_TIME);
        //return firstNameWarning.getText();

    }


    public String getLastNameWarning(){

        return elementUtils.getTextForElement(lastNameWarning,CommonUtils.EXPLICIT_WAIT_TIME);
       // return lastNameWarning.getText();

    }


    public String getEmailWarning(){

        return elementUtils.getTextForElement(emailWarning,CommonUtils.EXPLICIT_WAIT_TIME);
        //return emailWarning.getText();

    }

    public String getTelephoneWarning(){

        return elementUtils.getTextForElement(telephoneWarning,CommonUtils.EXPLICIT_WAIT_TIME);
        //return telephoneWarning.getText();

    }

    public String getPasswordWarning(){

        return elementUtils.getTextForElement(passwordWarning,CommonUtils.EXPLICIT_WAIT_TIME);
        //return passwordWarning.getText();

    }

    public String msgexistingEmailWarning(){

        return elementUtils.getTextForElement(existingEmailWarning,CommonUtils.EXPLICIT_WAIT_TIME);
       // return  existingEmailWarning.getText();

    }
}
