package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;
import pages.CheckoutPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void TC08_loginAddItemAndCheckout() {

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");

        // Step 2: Add product
        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstProductToCart();

        // Step 3: Checkout
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.completeCheckout();
    }
    @Test
    public void TC09_checkoutWithoutAddingItem() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // Verify Continue Shopping is shown for empty cart
        Assert.assertTrue(
                checkoutPage.isContinueShoppingVisibleForEmptyCart(),
                "Continue Shopping should be visible when cart is empty"
        );
    }


}

