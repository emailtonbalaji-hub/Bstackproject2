package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    private By buyButtons = By.cssSelector(".shelf-item__buy-btn");
    private By cartCount = By.cssSelector(".bag__quantity");

    private By cartSidebar = By.cssSelector(".float-cart");
    private By cartCloseDiv = By.xpath("//*[@id='__next']/div/div/div[2]/div[1]");




    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void addFirstProductToCart() {

        // ✅ Wait until at least ONE Buy button is present
        wait.until(ExpectedConditions.presenceOfElementLocated(buyButtons));

        // Get first Buy button
        List<WebElement> buttons = driver.findElements(buyButtons);

        // Wait until it is clickable
        wait.until(ExpectedConditions.elementToBeClickable(buttons.get(0))).click();

        // Wait for cart count to update
        wait.until(ExpectedConditions.textToBePresentInElementLocated(cartCount, "1"));
    }
    public void addMultipleProductsToCart(int count) {

        wait.until(ExpectedConditions.presenceOfElementLocated(buyButtons));

        for (int i = 0; i < count; i++) {
            driver.findElements(buyButtons).get(i).click();
        }

        // Verify cart count
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                cartCount, String.valueOf(count)));
    }

    private By removeBtn = By.cssSelector(".shelf-item__del");

    public void removeItemFromCart() {

        // 1️⃣ Remove item from cart
        wait.until(ExpectedConditions.elementToBeClickable(removeBtn)).click();

        // 2️⃣ Verify cart is empty
        wait.until(ExpectedConditions.invisibilityOfElementLocated(cartCount));

        // 3️⃣ Wait for close div to be present
        wait.until(ExpectedConditions.presenceOfElementLocated(cartCloseDiv));

        // 4️⃣ FORCE CLICK using JavaScript (🔥 KEY STEP)
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", driver.findElement(cartCloseDiv));

        // 5️⃣ Verify cart sidebar is closed
        wait.until(ExpectedConditions.invisibilityOfElementLocated(cartSidebar));
    }





}

