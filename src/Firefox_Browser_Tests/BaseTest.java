package Firefox_Browser_Tests;
import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.time.Duration;


public class BaseTest {
    protected WebDriver driver;

    @BeforeClass
    public  void Driver_setup() throws IOException, InterruptedException {
        String driverPath = System.getProperty("driverPath");
        driver = new org.openqa.selenium.firefox.FirefoxDriver();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

//    public static WebDriver driver;
//    String baseUrl = "https://metis.test.eanadev.org/";
//    @BeforeTest
//    public static void Driver_setup() throws IOException, InterruptedException {
//        String driverPath = System.getProperty("driverPath");
//        driver = new org.openqa.selenium.firefox.FirefoxDriver();
//    }
//
//        @Test
//        public void openBrowser() throws InterruptedException {
//            driver.get(baseUrl);
//
//            // maximize the browser
//            driver.manage().window().maximize();
//            //Thread.sleep(3000);
//            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        }
//
//
//    @AfterTest
//
//    public static void tearDown()
//    {
//        driver.quit();
//    }

}