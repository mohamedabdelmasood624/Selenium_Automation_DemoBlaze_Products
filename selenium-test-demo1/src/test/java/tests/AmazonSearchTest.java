package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class AmazonSearchTest {

    WebDriver driver;

    @Test
    public void searchProductOnAmazon() {

        //  determine browser
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        //  Open Amazon
        driver.get("https://www.amazon.com");

        //  Waits: Wait for search box
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));

        //  Type laptob and press ENTER
        driver.findElement(By.id("twotabsearchtextbox"))
                .sendKeys("laptop" + Keys.ENTER);

        //  Verify results page
        wait.until(ExpectedConditions.titleContains("laptop"));
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("laptop"),
                "Search results page not loaded!");

        System.out.println("Search successful. Title: " + driver.getTitle());
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
