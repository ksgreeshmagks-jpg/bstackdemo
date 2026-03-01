package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By signInButton = By.id("signin");

    private By usernameDropdown = By.id("username");
    private By passwordDropdown = By.id("password");

    private By loginButton = By.id("login-btn");
    //private By loginError = By.xpath("//div[contains(text(),'Invalid Username or Password')]");
    private By loginError = By.className("api-error");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void login(String username, String password) {

        // Click Sign In button
        wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();

        // Wait for username dropdown
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameDropdown));

        // Select username
        driver.findElement(usernameDropdown).click();
        driver.findElement(By.xpath("//div[text()='" + username + "']")).click();

        // Select password
        driver.findElement(passwordDropdown).click();
        driver.findElement(By.xpath("//div[text()='" + password + "']")).click();

        // Click Login
        driver.findElement(loginButton).click();

        // Wait until login completes (Products visible)
        //wait.until(ExpectedConditions.visibilityOfElementLocated(
                //By.cssSelector(".shelf-item")));
        
        
    }
    
    public boolean isErrorDisplayed() {
        try {
            return driver.findElement(loginError).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public boolean isLoginSuccessful() {
        return driver.findElements(By.cssSelector(".shelf-item")).size() > 0;
    }
}