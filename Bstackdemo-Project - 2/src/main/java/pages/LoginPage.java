package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    private By loginErrorMessage =
            By.xpath("//*[@id='__next']/div[2]/div/form/div[2]/h3");

    private By signInBtn = By.id("signin");
    private By username = By.id("react-select-2-input");
    private By password = By.id("react-select-3-input");
    private By loginBtn = By.id("login-btn");
    private By loginModal = By.cssSelector(".ReactModal__Overlay");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void login(String user, String pass) {

        // Open Sign In modal
        wait.until(ExpectedConditions.elementToBeClickable(signInBtn)).click();

        // Select username
        WebElement userInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(username));
        userInput.sendKeys(user);
        userInput.sendKeys(Keys.ENTER);

        // Select password
        WebElement passInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(password));
        passInput.sendKeys(pass);
        passInput.sendKeys(Keys.ENTER);

        // 🔥 Click Login button (CRITICAL STEP)
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();

        // Wait for modal to close → login complete
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loginModal));
    }
    public boolean isLogoutVisible() {
        By signInOrLogout = By.id("signin");

        String buttonText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(signInOrLogout)
        ).getText();

        return buttonText.equalsIgnoreCase("Logout");
    }

    public String getLoginErrorMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginErrorMessage)
        ).getText();
    }


}
