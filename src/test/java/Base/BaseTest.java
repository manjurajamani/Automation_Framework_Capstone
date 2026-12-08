package Base;

// What this class does:
// It opens the browser before every test and closes it after every test.
// Think of it like a helper: every test needs a browser, so instead of
// writing "open browser" in every test, we write it here only once.
// All test classes share this helper.

// Step 1: Import the tools we need
import org.openqa.selenium.WebDriver;                 // controls the browser
import org.openqa.selenium.chrome.ChromeDriver;      // opens Chrome
import org.openqa.selenium.chrome.ChromeOptions;     // Chrome settings
import org.openqa.selenium.edge.EdgeDriver;          // opens Edge
import org.openqa.selenium.edge.EdgeOptions;         // Edge settings
import org.openqa.selenium.support.ui.WebDriverWait; // waits for elements to load
import org.testng.annotations.AfterMethod;           // runs after every test
import org.testng.annotations.BeforeMethod;          // runs before every test
import org.testng.annotations.Parameters;            // reads the browser name from testng.xml

import java.time.Duration;                           // used for wait time in seconds

public class BaseTest {

    public WebDriver driver;
    public WebDriverWait wait;


    @BeforeMethod
    @Parameters("browser")
    public void Setup(String browser) {

        boolean inCI = System.getenv("CI") != null;

        if (browser.equalsIgnoreCase("edge")) {
            EdgeOptions edgeOptions = new EdgeOptions();
            if (inCI) {

                edgeOptions.addArguments("--headless=new");
            } else {

                System.setProperty("webdriver.edge.driver", "D:\\automation\\msedgedriver.exe");
            }
            driver = new EdgeDriver(edgeOptions);
        } else {
            ChromeOptions chromeOptions = new ChromeOptions();
            if (inCI) {

//                chromeOptions.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
                chromeOptions.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--disable-gpu", "--remote-allow-origins=*", "--window-size=1920,1080");
            }
            driver = new ChromeDriver(chromeOptions);
        }


        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}