package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;

public class AddToCartTest extends BaseTest {

    @Test
    public void addSingleItemTest() {

        LoginPage login = new LoginPage(driver);
        login.login("demouser", "testingisfun99");

        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        // Add 1 product
        product.addProductByIndex(0);

        // Open cart before verifying
        cart.openCart();

        // Verify 1 product in cart
        int count = cart.getCartItemCount();
        Assert.assertEquals(count, 1, "Product was not added to cart");
    }

    @Test
    public void addMultipleItemsTest() {

        LoginPage login = new LoginPage(driver);
        login.login("demouser", "testingisfun99");

        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        // Add two products
        product.addProductByIndex(0);
        product.addProductByIndex(1);

        // Open cart before verifying
        cart.openCart();

        // Verify 2 products in cart
        int count = cart.getCartItemCount();
        Assert.assertEquals(count, 2, "Multiple items were not added correctly");
    }

    @Test
    public void removeItemTest() {

        LoginPage login = new LoginPage(driver);
        login.login("demouser", "testingisfun99");

        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        // Add product
        product.addProductByIndex(0);

        // Open cart
        cart.openCart();

        // Verify item added
        int itemCountBefore = cart.getCartItemCount();
        Assert.assertTrue(itemCountBefore > 0,
                "Cart should contain item before removal");

        // Remove item
        cart.removeItem();

        // Verify cart is empty
        int itemCountAfter = cart.getCartItemCount();
        Assert.assertEquals(itemCountAfter, 0,
                "Cart should be empty after removing item");
    }
}