package StepDefinitions;

import Factory.DriverFactory;
import Pages.AccountRegistrationSuccessPage;
import Pages.HomePage;
import Pages.RegisterAccountPage;
import Utils.CommonUtils;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import javax.print.DocFlavor;
import java.util.Date;
import java.util.Map;

public class Register{
    WebDriver driver;
    private RegisterAccountPage registerAccountPage;
    private AccountRegistrationSuccessPage accountRegistrationSuccessPage;

    @Given("User Navigates to Register Account Page")
    public void user_navigates_to_register_account_page() {
        DriverFactory driverFactory = new DriverFactory();
        driver = driverFactory.getDriver();
        HomePage homePage = new HomePage(driver);
        homePage.clickOnMyAccountDropDown();
        registerAccountPage = homePage.clickOnMyAcc_RegisterButton();
    }

    @When("User Enters the details into below fields")
    public void user_enters_the_details_into_below_fields(DataTable dataTable) {
        Map<String, String> dataMap = dataTable.asMap(String.class, String.class);

        CommonUtils commonUtils = new CommonUtils();
        registerAccountPage.enterFirstName(dataMap.get("firstName"));
        registerAccountPage.enterLastName(dataMap.get("LastName"));
        registerAccountPage.enterEmail(commonUtils.generateEmailWithTimeStamp());
        registerAccountPage.enterTelePhone(dataMap.get("telephone"));
        registerAccountPage.enterPassword(dataMap.get("password"));
        registerAccountPage.confirmPassword(dataMap.get("ConfirmPassword"));
    }

    @When("User Enters the details into below fields with duplicate email")
    public void userEntersTheDetailsIntoBelowFieldsWith(DataTable dataTable) {
        Map<String, String> dataMap = dataTable.asMap(String.class, String.class);

        registerAccountPage.enterFirstName(dataMap.get("firstName"));
        registerAccountPage.enterLastName(dataMap.get("LastName"));
        registerAccountPage.enterEmail(dataMap.get("email"));
        registerAccountPage.enterTelePhone(dataMap.get("telephone"));
        registerAccountPage.enterPassword(dataMap.get("password"));
        registerAccountPage.confirmPassword(dataMap.get("ConfirmPassword"));
    }

    @And("User selects privacy policy check box")
    public void user_selects_privacy_policy_check_box() {

        registerAccountPage.clickPrivacyPolicyCheckBox();
    }

    @And("User Click on continue button")
    public void user_click_on_continue_button() {

        accountRegistrationSuccessPage = registerAccountPage.clickOnSubmitButton();
    }

    @Then("User account is created successfully")
    public void user_account_is_created_successfully() {

        Assert.assertEquals("Your Account Has Been Created!",accountRegistrationSuccessPage.actualAccountCreationTextMsg());
    }

    @And("User selects Yes for Subscribe for NewsLetter Option")
    public void user_selects_yes_for_subscribe_for_news_letter_option() {

        registerAccountPage.subscribeForNewsLetter();
    }

    @Then("User should get a proper warning message about duplicate email.")
    public void user_should_get_a_proper_warning_message_about_duplicate_email() {

        Assert.assertEquals("Warning: E-Mail Address is already registered!",registerAccountPage.msgexistingEmailWarning());
    }

    @When("User doesn't enter any details")
    public void user_doesnt_enter_any_details() {

        registerAccountPage.enterFirstName("");
        registerAccountPage.enterLastName("");
        registerAccountPage.enterEmail("");
        registerAccountPage.enterTelePhone("");
        registerAccountPage.enterPassword("");
        registerAccountPage.confirmPassword("");
    }

    @Then("User should get a proper warning message for every mandatory field.")
    public void user_should_get_a_proper_warning_message_for_every_mandatory_field() {

        Assert.assertEquals("First Name must be between 1 and 32 characters!",registerAccountPage.getFirstNameWarning());
        Assert.assertEquals("Last Name must be between 1 and 32 characters!",registerAccountPage.getLastNameWarning());
        Assert.assertEquals("E-Mail Address does not appear to be valid!",registerAccountPage.getEmailWarning());
        Assert.assertEquals("Telephone must be between 3 and 32 characters!",registerAccountPage.getTelephoneWarning());
        Assert.assertEquals("Password must be between 4 and 20 characters!",registerAccountPage.getPasswordWarning());
        Assert.assertEquals("Warning: You must agree to the Privacy Policy!",registerAccountPage.getPrivacyPolicyWarning());
    }

}
