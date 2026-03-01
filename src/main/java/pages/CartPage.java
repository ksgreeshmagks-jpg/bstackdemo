package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By cartIcon = By.cssSelector(".bag");
    private By cartItems = By.cssSelector(".float-cart__content .shelf-item");
    private By removeButton = By.cssSelector(".float-cart__content .shelf-item .shelf-item__del");
    private By checkoutButton = By.cssSelector(".buy-btn");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openCart() {

        wait.until(ExpectedConditions.presenceOfElementLocated(cartIcon));
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".float-cart__content")));
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public boolean isCartEmpty() {
        return driver.findElements(cartItems).size() == 0;
    }

    public void removeItem() {

        if (getCartItemCount() > 0) {

            wait.until(ExpectedConditions.elementToBeClickable(removeButton)).click();

            wait.until(driver ->
                    driver.findElements(cartItems).size() == 0
            );
        }
    }

    public void clickCheckout() {

        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }
}