package tests;

import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;

public class AddToCartTest extends BaseTest {

    @Test
    public void TC05_loginAndAddItemToCart() {

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");

        // Step 2: Add product
        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstProductToCart();
    }
    @Test
    public void TC06_addMultipleItemsToCart() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");

        ProductPage productPage = new ProductPage(driver);
        productPage.addMultipleProductsToCart(2);
    }

    @Test
    public void TC07_removeItemFromCart() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");

        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstProductToCart();
        productPage.removeItemFromCart();
    }


}


