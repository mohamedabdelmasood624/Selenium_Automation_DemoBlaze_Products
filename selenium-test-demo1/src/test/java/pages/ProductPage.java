package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.AlertUtils;

public class ProductPage {

    private WebDriver driver;

    private By addToCartBtn = By.linkText("Add to cart");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addToCart() {
        driver.findElement(addToCartBtn).click();
        AlertUtils.acceptAlert(driver);
    }
}
