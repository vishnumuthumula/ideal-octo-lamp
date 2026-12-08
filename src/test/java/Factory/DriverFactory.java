package Factory;

import Utils.CommonUtils;
import Utils.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariDriver;

import java.time.Duration;
import java.util.Properties;

public class DriverFactory {
     static WebDriver driver = null;

    public WebDriver initBrowser(String browserName){
        if(browserName.equalsIgnoreCase("Brave")){
            ChromeOptions options = new ChromeOptions();
            options.setBinary("/Applications/Brave Browser.app/Contents/MacOS/Brave Browser");
            options.addArguments("--start-maximized");
            WebDriverManager.chromedriver()
                    .browserVersion("158")
                    .setup();
            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
        } else if (browserName.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("safari")) {
            driver = new SafariDriver();
            driver.manage().window().maximize();
        }

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(CommonUtils.PAGE_LOAD_TIMEOUT));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(CommonUtils.IMPLICIT_WAIT_TIME));
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();

        return driver;


    }

    public WebDriver getDriver(){
        return driver;
    }
}
