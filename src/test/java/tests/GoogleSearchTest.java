package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class GoogleSearchTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    }

    @Test
    public void searchInGoogleTest(){
        driver.get("https://www.saucedemo.com");

        /*
        WebElement userNameInput = driver.findElement(By.id("user-name"));
        WebElement passwordInput = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));
         */

        WebElement userNameInput = wait.until(
          ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))
        );

        WebElement passwordInput = wait.until(
          ExpectedConditions.visibilityOfElementLocated(By.id("password"))
        );

        WebElement loginButton = wait.until(
          ExpectedConditions.elementToBeClickable(By.id("login-button"))
        );

        userNameInput.sendKeys("standard_user");
        passwordInput.sendKeys("secret_sauce");
        loginButton.click();

        wait.until(
          ExpectedConditions.urlContains("inventory.html")
        );

        String currentUrl = driver.getCurrentUrl();


        Assert.assertTrue(currentUrl.contains("inventory"),
                "El login no fue exitoso, no se abrio la pagina de productos");
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
