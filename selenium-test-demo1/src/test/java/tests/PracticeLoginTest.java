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

public class PracticeLoginTest {

    WebDriver driver;

    @Test
    public void positiveLoginTest() {

        //  Open Chrome browser
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        //  Go to practice login page
        driver.get("https://practicetestautomation.com/practice-test-login/");

        //  Wait until the username field is visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));

        // Enter Username
        driver.findElement(By.id("username"))
                .sendKeys("student");

        //  Enter Password
        driver.findElement(By.id("password"))
                .sendKeys("Password123");

        //  Click Submit button
        driver.findElement(By.id("submit")).click();

        //  Wait until new page loads — check URL contains success
        wait.until(ExpectedConditions.urlContains("logged-in-successfully"));
        Assert.assertTrue(driver.getCurrentUrl().contains("logged-in-successfully"),
                "URL does not contain success");

        //  Verify message on success page
        String pageText = driver.findElement(By.tagName("h1")).getText();
        Assert.assertTrue(pageText.contains("Logged In Successfully"),
                "Success text not found!");

        System.out.println("Login test passed! Success page text: " + pageText);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
