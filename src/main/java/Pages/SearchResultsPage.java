package Pages;

import Utils.CommonUtils;
import Utils.ElementUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResultsPage {
    WebDriver driver;
    private ElementUtils elementUtils;
    public SearchResultsPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
        elementUtils = new ElementUtils(driver);
    }

    @FindBy(linkText = "HP LP3065")
    private WebElement searchResultHPProduct;

    @FindBy(xpath = "//div[@id='content']/h2/following-sibling::p")
    private WebElement searchResultUnListedProduct;

    public String displaySearchResultHPProduct(){

        return elementUtils.getTextForElement(searchResultHPProduct, CommonUtils.EXPLICIT_WAIT_TIME);
        //return searchResultHPProduct.getText();
    }

    public String displaySearchResultUnListedProduct(){

        return elementUtils.getTextForElement(searchResultUnListedProduct,CommonUtils.EXPLICIT_WAIT_TIME);
        //return searchResultUnListedProduct.getText();
    }
}
