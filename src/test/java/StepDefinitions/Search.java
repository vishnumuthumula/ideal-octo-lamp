package StepDefinitions;

import Factory.DriverFactory;
import Pages.HomePage;
import Pages.SearchResultsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Properties;

public class Search {
    WebDriver driver;
    private HomePage homePage;
    private SearchResultsPage searchResultsPage;

    @Given("User Opens the Application")
    public void user_opens_the_application() {
        DriverFactory driverFactory = new DriverFactory();
        driver = driverFactory.getDriver();
        homePage = new HomePage(driver);
    }

    @When("user enters valid product {string} into search box")
    public void user_enters_valid_product_into_search_box(String product) {

        homePage.enterProductDetailsIntoSearchBox(product);
    }

    @And("user clicks on search  button")
    public void user_clicks_on_search_button() {

        searchResultsPage = homePage.clickOnSearchButton();
    }

    @Then("User should be displayed with valid results in search results page")
    public void user_should_be_displayed_with_valid_results_in_search_results_page() {

       Assert.assertEquals("HP LP3065", searchResultsPage.displaySearchResultHPProduct());
    }

    @When("user enters unlisted product {string} into search box")
    public void user_enters_unlisted_product_into_search_box(String product) {

        homePage.enterProductDetailsIntoSearchBox(product);
    }

    @Then("Search result page should be displayed with a valid message")
    public void search_result_page_should_be_displayed_with_a_valid_message() {

        Assert.assertEquals("There is no product that matches the search criteria.",searchResultsPage.displaySearchResultUnListedProduct());
    }

    @When("user doesnt enter any product details")
    public void user_doesnt_enter_any_product_details() {

      homePage.enterProductDetailsIntoSearchBox("");
    }

}
