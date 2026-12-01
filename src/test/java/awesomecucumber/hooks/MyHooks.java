package awesomecucumber.hooks;

import awesomecucumber.context.TestContext;
import awesomecucumber.factory.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class MyHooks {
    private final TestContext context;

    public MyHooks(TestContext context) { this.context = context; }

    @Before
    public void before(Scenario scenario) {
        System.out.println("START: " + scenario.getName());
        context.driver = DriverManager.getDriver();      // same browser every time
    }

    @After
    public void after(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] shot = ((TakesScreenshot) context.driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(shot, "image/png", "Failure screenshot");
        }
        context.driver.manage().deleteAllCookies();       // reset state, but keep the browser open
        System.out.println("END: " + scenario.getName() + " -> " + scenario.getStatus());
    }

    @AfterAll
    public static void afterAll() {
        DriverManager.quitDriver();                       // runs once, after the last scenario
    }
}