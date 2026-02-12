package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {

    WebDriver driver;

    @Test
    public void loginTest() {

        // Open Chrome browser
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        //  Open login page
        driver.get("https://the-internet.herokuapp.com/login");

        // Wait until username field visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));

        // Enter username
        driver.findElement(By.id("username"))
                .sendKeys("tomsmith");

        //  Enter password
        driver.findElement(By.id("password"))
                .sendKeys("SuperSecretPassword!");

        //  Click Login
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        //  Verify successful login message
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));


        String successMessage = driver.findElement(By.id("flash")).getText();

        Assert.assertTrue(successMessage.contains("You logged into a secure area!"),
                "Login failed!");

        System.out.println("Login successful!");

    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
