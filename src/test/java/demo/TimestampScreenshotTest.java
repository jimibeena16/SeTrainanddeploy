package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import utils.TimestampScreenshotUtil;

public class TimestampScreenshotTest {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userName")).sendKeys("Jimi");

        driver.findElement(By.id("userEmail")).sendKeys("jimi@test.com");

        TimestampScreenshotUtil.captureScreenshot(driver);

        driver.quit();
    }
}