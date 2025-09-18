package Edge_Browser_Tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

import static util.ConfigReader.getUrl;

public class LoginPage {

    WebDriver driver;

    // Constructor receives WebDriver
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToLogin() {
        driver.get("https://metis.test.eanadev.org/");
    }
//    public void navigateToLogin() throws IOException {
//        driver.get(getUrl());
//    }

    public void enterCredentials(String username, String password) throws IOException, InterruptedException {

        Thread.sleep(2000);
        driver.findElement(By.xpath("/html/body/app-root/app-header/div/header/div/div[2]/ul/li/a")).click();
        driver.findElement(By.xpath("/html/body/app-root/app-header/div/header/div/div[2]/ul/li/ul/li[1]/a")).click();

        driver.findElement(By.id("email")).sendKeys("deepti.pandit@europeana.eu");
        driver.findElement(By.id("password")).sendKeys("July@2020");

//        driver.findElement(By.id("username")).sendKeys(username);
//        driver.findElement(By.id("password")).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(By.xpath("/html/body/div/div/div/div/main/div[2]/form/div[3]/div/div/div[2]/input")).click();

    }

}
