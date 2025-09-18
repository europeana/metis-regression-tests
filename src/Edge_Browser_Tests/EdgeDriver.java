package Edge_Browser_Tests;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.time.Duration;

import static util.ConfigReader.getUrl;


public class EdgeDriver {
    public static WebDriver driver;
    @BeforeClass

    public static void Driver_setup() throws IOException, InterruptedException {
        String driverPath = System.getProperty("driverPath1");
        driver = new org.openqa.selenium.edge.EdgeDriver();
        driver.get(getUrl());

        // maximize the browser
        driver.manage().window().maximize();
        //Thread.sleep(3000);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterClass

    public static void tearDown() {
        driver.quit();
        }
    }



