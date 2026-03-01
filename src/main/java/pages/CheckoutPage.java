package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/*
 * CheckoutPage
 * Handles checkout process.
 */

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    private By checkoutBtn = By.className("buy-btn");
    private By firstName = By.id("firstNameInput");
    private By lastName = By.id("lastNameInput");
    private By address = By.id("addressLine1Input");
    private By submitOrder = By.id("checkout-shipping-continue");
    private By successMessage = By.xpath("//*[contains(text(),'Thank you for your order')]");


    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }
    
    public boolean isOrderSuccessful() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage))
                       .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void completeCheckout() {

        driver.findElement(checkoutBtn).click();

        driver.findElement(firstName).sendKeys("John");
        driver.findElement(lastName).sendKeys("Doe");
        driver.findElement(address).sendKeys("New York");

        driver.findElement(submitOrder).click();
    }
    
    
}