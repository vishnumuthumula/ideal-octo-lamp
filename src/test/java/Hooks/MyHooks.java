package Hooks;

import Factory.DriverFactory;
import Utils.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.Properties;

public class MyHooks {

    WebDriver driver;
    @Before
    public void setUp(){
        DriverFactory driverFactory = new DriverFactory();
        ConfigReader configReader = new ConfigReader();
        Properties properties =  configReader.initProperties();
        driver = driverFactory.initBrowser(properties.getProperty("Browser"));
        driver.get(properties.getProperty("URL"));
    }

    @After
    public void tearDown(Scenario scenario){

        String scenarioName = scenario.getName().replace(" ", "_");

        if(scenario.isFailed()){
            byte[] srcScreenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(srcScreenshot, "image/png", scenarioName);
        }

        driver.quit();
    }

}
