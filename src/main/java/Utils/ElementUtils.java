package Utils;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;

public class ElementUtils {

    WebDriver driver;
    WebDriverWait wait;

    public ElementUtils(WebDriver driver){
        this.driver = driver;
    }
    public void clickOnWebElement(WebElement webElement, long durationInSeconds){
        WebElement element = waitForElement(webElement, durationInSeconds);
        element.click();
    }

    public void typeTextIntoWebElement(WebElement webElement, String textToEnter, long durationInSeconds){
        WebElement element = waitForElement(webElement, durationInSeconds);
        element.click();
        element.clear();
        element.sendKeys(textToEnter);
    }

    public WebElement waitForElement(WebElement webElement, long durationInSeconds){
        
        WebElement element = null;
        try {
             wait = new WebDriverWait(driver, Duration.ofSeconds(durationInSeconds));
             element = wait.until(ExpectedConditions.elementToBeClickable(webElement));
        }
        catch (Exception e){
            System.out.println(e);
        }
           return element;
    }

    public void selectOptionInDropDown(WebElement webElement, String dropDownOption, long durationInSeconds){

        WebElement element = waitForElement(webElement,durationInSeconds);
        Select select = new Select(element);
        select.selectByVisibleText(dropDownOption);
    }

    public void acceptAlert(long durationInSeconds){

        Alert alert = waitForAlert(durationInSeconds);
        alert.accept();
    }

    public void dismissAlert(long durationInSeconds){
        Alert alert = waitForAlert(durationInSeconds);
        alert.dismiss();
    }

    public Alert waitForAlert(long durationInSeconds){
       Alert alert = null;
       try {
           wait = new WebDriverWait(driver, Duration.ofSeconds(durationInSeconds));
           alert = wait.until(ExpectedConditions.alertIsPresent());
       }
       catch (Exception e){
           System.out.println(e);
       }
        return alert;
    }

    public void performMouseActions(WebElement webElement, long durationInSeconds){

        WebElement element=visibiltyOfElement(webElement,durationInSeconds);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).click().build().perform();

    }

    public WebElement visibiltyOfElement(WebElement webElement, long durationInSeconds){
        wait = new WebDriverWait(driver, Duration.ofSeconds(durationInSeconds));
        WebElement element = wait.until(ExpectedConditions.visibilityOf(webElement));
        return element;
    }

    public void javaScriptClick(WebElement webElement, long durationInSeconds){
        WebElement element = visibiltyOfElement(webElement, durationInSeconds);
        JavascriptExecutor javaScriptExecutor = ((JavascriptExecutor) driver);
        javaScriptExecutor.executeScript("arguments[0].click()",element);
    }

    public void javaScriptEnterText(WebElement webElement, long durationInSeconds, String textToEnter){

        WebElement element = visibiltyOfElement(webElement, durationInSeconds);
        JavascriptExecutor javaScriptExecutor = ((JavascriptExecutor) driver);
        javaScriptExecutor.executeScript("arguments[0].value='"+textToEnter+"'",element);
    }

    public String getTextForElement(WebElement webElement, long durationInSeconds){
        WebElement element = waitForElement(webElement,durationInSeconds);
        return webElement.getText();

    }

    public boolean displayStatusOfWebElement(WebElement webElement, long durationInSeconds){
       try {
           WebElement element = visibiltyOfElement(webElement, durationInSeconds);
           return element.isDisplayed();
       } catch (Exception e) {
           throw new RuntimeException(e);
       }

    }

}
