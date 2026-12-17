package demo;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicFrameExample {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/frames");

        WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement frame = wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.id("frame1")));

        driver.switchTo().frame(frame);

        String text =  driver.findElement(By.id("sampleHeading")).getText();

        System.out.println(text);

        driver.switchTo().defaultContent();

        driver.quit();
    }
}
