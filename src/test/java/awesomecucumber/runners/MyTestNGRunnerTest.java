package awesomecucumber.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        plugin = {"pretty", "html:target/cucumber/cucumber.html"},
        glue = {"awesomecucumber"},
        features = "src/test/resources/awesomecucumber",
        monochrome = true
)
public class MyTestNGRunnerTest extends AbstractTestNGCucumberTests {
}