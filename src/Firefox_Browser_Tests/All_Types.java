package Firefox_Browser_Tests;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import util.ConfigReader;

import java.awt.*;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

//import static Firefox_Browser_Tests.FirefoxDriver.driver;
//import static Firefox_Browser_Tests.BaseTest.driver;

public class All_Types extends BaseTest {

        @Test
        public void testLoginFunctionality() throws IOException, InterruptedException {
                // Pass WebDriver to LoginPage
                LoginPage loginPage = new LoginPage(getDriver());

                loginPage.navigateToLogin();
                loginPage.enterCredentials("testuser", "testpass");
                loginPage.clickLogin();
                //public WebDriver driver;

//            String driverPath = System.getProperty("driverPath");
//            WebDriver driver = new FirefoxDriver();
                        //driver.get(baseUrl);
//            // maximize the browser
//            driver.manage().window().maximize();
                        Thread.sleep(5000);

//                        driver.findElement(By.xpath("/html/body/app-root/app-header/div/header/div/div[2]/ul/li/a")).click();
//                        driver.findElement(By.xpath("/html/body/app-root/app-header/div/header/div/div[2]/ul/li/ul/li[1]/a")).click();
//                        //  driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys(new CharSequence[]{ConfigReader.getUsername()});
                        //driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(new CharSequence[]{ConfigReader.getPassword()});
                        //driver.findElement(By.xpath("/html/body/div/div/div/div/main/div[2]/form/div[3]/div/div/div[2]/input")).click();
                        Thread.sleep(2000);
                        driver.findElement(By.xpath("/html/body/app-root/div/div/ng-component/div/div[1]/a/span[2]")).click();
                        Set<String> windowhandles = driver.getWindowHandles();
                        System.out.println(windowhandles);
                        Iterator<String> iterator = windowhandles.iterator();
                        String parent_iterator = (String) iterator.next();
                        String child_iterator = (String) iterator.next();
                        driver.switchTo().window(child_iterator);
                        Thread.sleep(2000);
                        driver.findElement(By.xpath("//*[@id=\"dataset-name\"]")).sendKeys(new CharSequence[]{"Firefox_Test_driver_test"});
                        driver.findElement(By.xpath("//*[@id=\"provider\"]")).sendKeys(new CharSequence[]{"Automation"});
                        WebElement dropdown = driver.findElement(By.id("country"));
                        dropdown.findElement(By.xpath("//option[. = 'Georgia']")).click();
                        dropdown = driver.findElement(By.id("language"));
                        dropdown.findElement(By.xpath("//option[. = 'Gaelic (Scottish)']")).click();
                        Thread.sleep(2000L);
                        driver.findElement(By.xpath("/html/body/app-root/div/div/app-newdataset/div/div[2]/app-datasetform/div/form/div/div[12]/app-loading-button/button/span")).click();
                        Thread.sleep(2000L);
                        Actions action = new Actions(driver);
                        action.sendKeys(new CharSequence[]{Keys.TAB}).build().perform();
                        action.sendKeys(new CharSequence[]{Keys.ENTER}).build().perform();
                        Thread.sleep(3000L);
                        action.sendKeys(new CharSequence[]{Keys.SPACE}).build().perform();
                        driver.findElement(By.cssSelector("body > app-root > div > div > app-dataset > div > div > app-workflow-header > div > div.full-view > span.shortcuts > a:nth-child(1)")).click();
                        Thread.sleep(2000L);
                        action.sendKeys(new CharSequence[]{Keys.TAB}).build().perform();
                        action.sendKeys(new CharSequence[]{Keys.TAB}).build().perform();
                        action.sendKeys(new CharSequence[]{Keys.SPACE}).build().perform();
                        action.sendKeys(new CharSequence[]{Keys.TAB}).build().perform();
                        driver.findElement(By.cssSelector("#url")).sendKeys(new CharSequence[]{"https://metis-repository-rest.test.eanadev.org/repository/zip/deepti_all_types.zip"});
                        Thread.sleep(2000L);
                        action.sendKeys(new CharSequence[]{Keys.TAB}).build().perform();
                        action.sendKeys(new CharSequence[]{Keys.TAB}).build().perform();
                        action.sendKeys(new CharSequence[]{Keys.TAB}).build().perform();
                        action.sendKeys(new CharSequence[]{Keys.ENTER}).build().perform();
                        Thread.sleep(2000L);
                        driver.findElement(By.cssSelector(".submit")).click();
                        WebElement dataset_name = driver.findElement(By.xpath("/html/body/app-root/div/div/app-dataset/div/div/div[1]/div[1]/app-generalinfo/div/div[1]"));
                        WebElement no_of_published_records = driver.findElement(By.xpath("/html/body/app-root/div/div/app-dataset/div/div/div[1]/div[1]/app-generalinfo/div/dl/dd[2]"));
                        driver.navigate().back();
                        WebElement dataset_Id = driver.findElement(By.xpath("/html/body/app-root/div/div/app-dataset/div/div/div[3]/app-datasetform/div/form/div/div[1]/span"));
                        System.out.println("The Dataset Id is :" + dataset_Id.getText());
                        System.out.println("The Dataset name is :" + dataset_name.getText());
                        Thread.sleep(300000L);
                        System.out.println("Number of items published : " + no_of_published_records.getText());
                        driver.quit();

                }
        }
