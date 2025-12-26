package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    // Cart
    private By orderConfirmationMessage = By.id("confirmation-message");

    private By cartIcon = By.cssSelector(".bag");
    private By cartQty = By.cssSelector(".bag__quantity");
    private By cartSidebar = By.cssSelector(".float-cart");

    // Checkout button INSIDE cart
    private By checkoutBtn = By.xpath("//button[text()='Checkout']");

    // Checkout form
    private By continueShoppingBtn =
            By.xpath("//*[contains(text(),'Continue Shopping')]");

    private By firstName = By.id("firstNameInput");
    private By lastName = By.id("lastNameInput");
    private By address = By.id("addressLine1Input");
    private By state = By.id("provinceInput");
    private By postalCode = By.id("postCodeInput");
    private By submitBtn = By.id("checkout-shipping-continue");

    // Success
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void completeCheckout() {

        // 1️⃣ Ensure item is in cart
        wait.until(ExpectedConditions.textToBePresentInElementLocated(cartQty, "1"));

        // 2️⃣ Open cart sidebar via JS (safe)
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("document.querySelector('.float-cart').classList.add('float-cart--open');");

        wait.until(ExpectedConditions.visibilityOfElementLocated(cartSidebar));

        // 3️⃣ Locate Checkout DIV (your XPath – made safer)
        By checkoutDiv = By.xpath("//*[@id='__next']//div[contains(@class,'float-cart')]//div[contains(@class,'buy-btn')]");

        // 4️⃣ Wait for presence (NOT clickability)
        wait.until(ExpectedConditions.presenceOfElementLocated(checkoutDiv));

        // 5️⃣ JS CLICK (🔥 THIS IS THE KEY)
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", driver.findElement(checkoutDiv));

        // 6️⃣ Fill checkout form
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName))
                .sendKeys("Pranav");

        driver.findElement(lastName).sendKeys("Singh");
        driver.findElement(address).sendKeys("Pune");
        driver.findElement(state).sendKeys("MH");
        driver.findElement(postalCode).sendKeys("411047");

        // 7️⃣ Submit order
        wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();

        // 8️⃣ Verify success
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderConfirmationMessage));
   }
    public boolean isCheckoutBlocked() {
        try {
            // Try to locate checkout element WITHOUT adding item
            By checkoutDiv = By.xpath("//*[@id='__next']//div[contains(@class,'float-cart')]//div[contains(@class,'buy-btn')]");

            wait.until(ExpectedConditions.presenceOfElementLocated(checkoutDiv));
            return false; // checkout available (should NOT happen)
        } catch (Exception e) {
            return true; // checkout blocked as expected
        }
    }
    public boolean isContinueShoppingVisibleForEmptyCart() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(continueShoppingBtn)
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


}


