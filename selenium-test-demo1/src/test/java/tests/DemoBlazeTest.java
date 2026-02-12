package tests;

import data.TestData;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.*;
import procedures.*;
import utils.WebDriverUtils;

public class DemoBlazeTest {

    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverUtils.getDriver();
        driver.get(TestData.URL);
    }

    @Test
    public void loginAddToCartAndCheckout() {

        LoginProcedure login = new LoginProcedure(new LoginPage(driver));
        CheckoutProcedure checkout = new CheckoutProcedure(
                new HomePage(driver),
                new ProductPage(driver),
                new CartPage(driver)
        );

        login.login(TestData.USERNAME, TestData.PASSWORD);

        checkout.buyProduct(
                TestData.PRODUCT_NAME,
                TestData.NAME,
                TestData.COUNTRY,
                TestData.CITY,
                TestData.CREDIT_CARD,
                TestData.MONTH,
                TestData.YEAR
        );

        Assert.assertTrue(new CartPage(driver).isOrderSuccessful(),
                "Order should be completed successfully");
    }

    @AfterMethod
    public void tearDown() {
        WebDriverUtils.quitDriver();
    }
}
