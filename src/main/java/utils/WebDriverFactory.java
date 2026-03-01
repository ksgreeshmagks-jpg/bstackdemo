package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

/*
 * WebDriverFactory
 * Responsible for initializing and returning WebDriver instance.
 * Centralized driver management prevents duplication.
 */

public class WebDriverFactory {

    public static WebDriver getDriver() {

        // Automatically downloads matching ChromeDriver
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://bstackdemo.com/");

        return driver;
    }
}