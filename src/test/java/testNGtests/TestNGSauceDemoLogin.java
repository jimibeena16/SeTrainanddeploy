package testNGtests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import utils.DriverFactory;

import org.testng.annotations.AfterMethod;

public class TestNGSauceDemoLogin {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

     //   driver = new ChromeDriver();
    	driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void loginTest() {
    
        driver.findElement(By.id("user-name")).sendKeys("standard_user12");  
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        String currentUrl = driver.getCurrentUrl();

       Assert.assertTrue(currentUrl.contains("inventory"),"Login Failed");
       System.out.println("Login Successful");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
