package procedures;

import org.testng.Reporter;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import utils.WaitUtils;

public class CheckoutProcedure {

    private HomePage homePage;
    private ProductPage productPage;
    private CartPage cartPage;

    public CheckoutProcedure(HomePage homePage,
                             ProductPage productPage,
                             CartPage cartPage) {
        this.homePage = homePage;
        this.productPage = productPage;
        this.cartPage = cartPage;
    }

    public void buyProduct(String productName,
                           String name, String country, String city,
                           String card, String month, String year) {

        Reporter.log("STEP 5: Select product → " + productName);
        homePage.selectProduct(productName);
        WaitUtils.sleep(2000);

        Reporter.log("STEP 6: Add product to cart");
        productPage.addToCart();
        WaitUtils.sleep(2000);

        Reporter.log("STEP 7: Open cart page");
        cartPage.openCart();
        WaitUtils.sleep(2000);

        Reporter.log("STEP 8: Fill checkout form");
        cartPage.placeOrder(name, country, city, card, month, year);
        WaitUtils.sleep(2000);

        Reporter.log("STEP 9: Order placed successfully");
    }
}
