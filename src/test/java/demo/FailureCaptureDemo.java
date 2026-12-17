package demo;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.ScreenshotUtil;

public class FailureCaptureDemo {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        driver.get("https://demoqa.com");

        String actualTitle = driver.getTitle();
        String expectedTitle = "Google";

        if(actualTitle.equals(expectedTitle))
        {
            System.out.println("Test Passed");
        }
        else
        {
            System.out.println("Test Failed");
            ScreenshotUtil.captureScreenshot(driver,  "FailedValidation");
        }

        driver.quit();
    }
}