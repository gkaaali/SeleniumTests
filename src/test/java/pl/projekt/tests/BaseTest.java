package pl.projekt.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigLoader;

public class BaseTest {
    protected WebDriver driver;

    private final Boolean HEADLESS_MODE = true;
    protected final String VALID_USERNAME = ConfigLoader.getProperty("app.username");
    protected final String VALID_PASSWORD = ConfigLoader.getProperty("app.password");

    @BeforeMethod
    public void  setUp() {
        ChromeOptions options = new ChromeOptions();

        if (HEADLESS_MODE) {
            options.addArguments("--headless");
        }

        driver = new ChromeDriver(options);
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
