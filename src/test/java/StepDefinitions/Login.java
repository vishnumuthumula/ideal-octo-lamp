package StepDefinitions;

import Factory.DriverFactory;
import Pages.AccountPage;
import Pages.HomePage;
import Pages.LoginPage;
import Utils.CommonUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class Login {

   WebDriver driver;
   private LoginPage loginPage;
   private AccountPage accountPage;
   private CommonUtils commonUtils;

    @Given("User Navigates to login page")
    public void user_Navigates_to_login_page(){
        DriverFactory driverFactory = new DriverFactory();
        driver = driverFactory.getDriver();
        HomePage homePage = new HomePage(driver);
        homePage.clickOnMyAccountDropDown();
        loginPage = homePage.clickOnMyAcc_LoginButton();

    }

    @And("^User enters valid email address (.+)$")
    public void user_enters_valid_email_address(String email) {

        loginPage.enterEmailAddress(email);
    }

    @And("^User enters valid password (.+)$")
    public void user_enters_valid_password(String password) {

        loginPage.enterPassWord(password);
    }

    @And("User Clicks on Login Button")
    public void user_clicks_on_login_button() {

        accountPage =loginPage.clickLoginButton();
    }

    @Then("User is successfully Logged in")
    public void user_is_successfully_logged_in() {

        Assert.assertTrue(accountPage.isDisplayed_EditYourAccountInformationOption());
    }

    @When("User enters invalid email address")
    public void user_enters_invalid_email_address() {

        commonUtils = new CommonUtils();
        loginPage.enterEmailAddress(commonUtils.generateEmailWithTimeStamp());
    }

    @And("User enters invalid password {string}")
    public void user_enters_invalid_password(String invalidpwd) {

        loginPage.enterPassWord(invalidpwd);
    }

    @Then("Valid Warning Message about invalid credentials Should Be displayed")
    public void valid_warning_message_about_invalid_credentials_should_be_displayed() {

        Assert.assertEquals("Warning: No match for E-Mail Address and/or Password.",loginPage.warningInvalidEmailOrPassword());
    }

    @When("User doesn't enter any email")
    public void user_doesnt_enter_any_email() {

        loginPage.enterEmailAddress("");
    }

    @And("User doesn't enter any password")
    public void user_doesnt_enter_any_password() {

        loginPage.enterPassWord("");
    }

}
