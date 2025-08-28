package Base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

public class TestBase {

    public WebDriver driver;

    @BeforeClass
    public void startDriver() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // Maximize window
        driver.manage().window().maximize();

        // Implicit wait (Selenium 4 style)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Navigate to URL
        driver.get("https://testpages.herokuapp.com/styled/apps/triangle/triangle001.html");
    }

    @AfterClass
    public void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}
