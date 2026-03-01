package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseTest;
import pages.LoginPage;
import java.time.Duration;

public class LoginTest extends BaseTest {

    // Login with valid credentials
    @Test
    public void TC_001_validLoginTest() {

        LoginPage login = new LoginPage(driver);

        login.login("demouser", "testingisfun99");
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until products load
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".shelf-item")));

        Assert.assertTrue(login.isLoginSuccessful(),
                "User should login successfully with valid credentials");
    }


    // Login with invalid credentials
    @Test
    public void TC_002_invalidLoginTest() {

        LoginPage login = new LoginPage(driver);

        login.login("demouser", "");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for error message instead of products
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Invalid')]")));

        Assert.assertTrue(login.isErrorDisplayed(),
                "Error message should appear for invalid credentials");
    }


    // Login with empty username/password
    @Test
    public void TC_003_emptyLoginTest() {

        LoginPage login = new LoginPage(driver);

        try {
            login.login("", "");
        } catch (Exception e) {
            // Expected due to dropdown selection failure
        }
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until products load
        //wait.until(ExpectedConditions.visibilityOfElementLocated(
                //By.cssSelector(".shelf-item")));

        Assert.assertFalse(login.isLoginSuccessful(),
                "Login should NOT succeed with empty credentials");
    }
}