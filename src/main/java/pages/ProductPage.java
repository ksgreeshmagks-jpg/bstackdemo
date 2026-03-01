package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Product cards
    private By products = By.cssSelector(".shelf-item");

    // Add to cart buttons
    private By addButtons = By.cssSelector(".shelf-item__buy-btn");

    // Cart badge count (top right number)
    private By cartCount = By.cssSelector(".bag__quantity");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Add product by index
    public void addProductByIndex(int index) {

        // Wait until products are loaded
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(products, 0));

        List<WebElement> buttons = driver.findElements(addButtons);

        if (index >= buttons.size()) {
            throw new IllegalArgumentException("Invalid product index");
        }

        WebElement button = buttons.get(index);

        wait.until(ExpectedConditions.elementToBeClickable(button)).click();

        // Wait for cart badge to appear or update
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartCount));
    }

    // Add first product 
    public void addFirstProductToCart() {
        addProductByIndex(0);
    }
}