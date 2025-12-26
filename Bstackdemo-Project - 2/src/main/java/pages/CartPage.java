package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    WebDriver driver;
    By removeBtn = By.cssSelector(".shelf-item__del");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void removeItem() {
        driver.findElement(removeBtn).click();
    }
}