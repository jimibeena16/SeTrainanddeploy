package demo;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class ElementScreenshot {

    public static void main(String[] args) throws IOException, InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        driver.get("https://demoqa.com/text-box");
        Thread.sleep(2000);

        WebElement element =  driver.findElement(By.id("userName"));

        File source = element.getScreenshotAs(OutputType.FILE);
        File destination = new File("Screenshots/UserNameTextbox.png");
        Files.copy(source, destination);

        System.out.println("Element Screenshot Captured");

        driver.quit();
    }
}