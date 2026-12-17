package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.ScreenshotUtil;

public class ScreenshotTest {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demoqa.com");

        ScreenshotUtil.captureScreenshot( driver, "DemoQAHomePage");

        driver.quit();
    }
}