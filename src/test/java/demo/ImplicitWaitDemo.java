package demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWaitDemo {

    public static void main(String[] args) {

      WebDriver driver = new ChromeDriver();

       driver.manage().window().maximize();

        // --------------------------
        // IMPLICIT WAIT
        // --------------------------

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));

        driver.get("https://demoqa.com/dynamic-properties");

        WebElement element = driver.findElement(By.id("visibleAfter"));

        System.out.println(element.getText());

        driver.quit();
    }
}

