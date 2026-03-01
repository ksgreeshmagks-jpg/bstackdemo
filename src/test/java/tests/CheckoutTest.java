package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void checkoutWithoutCartTest() {

        LoginPage login = new LoginPage(driver);
        login.login("demouser", "testingisfun99");

        CartPage cartPage = new CartPage(driver);

        cartPage.openCart();

        Assert.assertTrue(cartPage.isCartEmpty(),
                "Cart should be empty");
    }

    @Test
    public void placeOrderTest() {

        LoginPage login = new LoginPage(driver);
        login.login("demouser", "testingisfun99");

        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        productPage.addProductByIndex(0);

        cartPage.openCart();
        cartPage.clickCheckout();

     // Wait for checkout page to load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstNameInput")));

        // Assertion
        Assert.assertTrue(driver.findElement(By.id("firstNameInput")).isDisplayed(),
                "Checkout page should be displayed after clicking Checkout");
    }
}