package Chrome_browser_Tests;


import Firefox_Browser_Tests.BaseTest;
import Firefox_Browser_Tests.LoginPage;
import org.junit.Before;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import util.ConfigReader;

import java.awt.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import static util.ConfigReader.*;

public class Date_Normalization extends BaseTest {

    @Test

        public void testLoginFunctionality() throws IOException, InterruptedException {
            // Pass WebDriver to LoginPage
            Firefox_Browser_Tests.LoginPage loginPage = new LoginPage(getDriver());

            loginPage.navigateToLogin();
            loginPage.enterCredentials("testuser", "testpass");
            loginPage.clickLogin();
            Thread.sleep(2000);
            driver.findElement(By.xpath("/html/body/app-root/div/div/ng-component/div/div[1]/a/span[2]")).click();
            Set<String> windowhandles = driver.getWindowHandles();
            System.out.println(windowhandles);
            Iterator<String> iterator = windowhandles.iterator();
            String parent_iterator = (String)iterator.next();
            String child_iterator = (String)iterator.next();
            driver.switchTo().window(child_iterator);
            Thread.sleep(2000);
            driver.findElement(By.xpath("//*[@id=\"dataset-name\"]")).sendKeys(new CharSequence[]{"chrome_Test_Sanity_Release"});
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
