package Runner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/FeatureFiles",
        glue = {"StepDefinitions","Hooks"},
        plugin = {"pretty","html:target/CucumberReports/CucumberReport.html"},
        publish = true ///publish the HTML reports to cloud

)
public class TestRunner {
}
