package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class ParameterizedXpathDemo {

    static WebDriver driver;

    // Reusable method with parameterized XPath
    public static void selectProduct(String productName) {

        String xpath = "//div[text()='" + productName + "']";

        driver.findElement(By.xpath(xpath)).click();

        System.out.println("Product clicked: " + productName);
    }

    public static void main(String[] args) {

        // Launch Browser
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open Application
        driver.get("https://www.saucedemo.com/");

        // Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Click products using same XPath
        selectProduct("Sauce Labs Backpack");

        driver.navigate().back();

        selectProduct("Sauce Labs Bike Light");

        driver.navigate().back();

        selectProduct("Sauce Labs Onesie");

        driver.navigate().back();

        // Close Browser
        driver.quit();
    }
}