package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private WebDriver driver;

    private By cartMenu = By.id("cartur");
    private By placeOrderBtn = By.xpath("//button[text()='Place Order']");

    private By name = By.id("name");
    private By country = By.id("country");
    private By city = By.id("city");
    private By card = By.id("card");
    private By month = By.id("month");
    private By year = By.id("year");
    private By purchaseBtn = By.xpath("//button[text()='Purchase']");
    private By successMsg = By.xpath("//h2[text()='Thank you for your purchase!']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openCart() {
        driver.findElement(cartMenu).click();
    }

    public void placeOrder(String n, String c, String ci, String cr, String m, String y) {
        driver.findElement(placeOrderBtn).click();
        driver.findElement(name).sendKeys(n);
        driver.findElement(country).sendKeys(c);
        driver.findElement(city).sendKeys(ci);
        driver.findElement(card).sendKeys(cr);
        driver.findElement(month).sendKeys(m);
        driver.findElement(year).sendKeys(y);
        driver.findElement(purchaseBtn).click();
    }

    public boolean isOrderSuccessful() {
        return driver.findElement(successMsg).isDisplayed();
    }
}
