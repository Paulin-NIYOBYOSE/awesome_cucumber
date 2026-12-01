package awesomecucumber.factory;

import org.openqa.selenium.WebDriver;

public class DriverManager {
    private static WebDriver driver;

    public static synchronized WebDriver getDriver() {
        if (driver == null) {
            driver = DriverFactory.initializeDriver(System.getProperty("browser", "chrome"));
        }
        return driver;
    }

    public static synchronized void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
