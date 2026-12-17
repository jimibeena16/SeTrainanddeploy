package demo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class NewWindowUsingSet {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/browser-windows");
        driver.manage().window().maximize();

        String parentWindow = driver.getWindowHandle();

        driver.findElement(By.id("windowButton")).click();

        Set<String> allWindows = driver.getWindowHandles();

        for(String window : allWindows)
        {
            if(!window.equals(parentWindow))
            {
                driver.switchTo().window(window);

                System.out.println(driver.findElement(By.id("sampleHeading")).getText());

                driver.close();

                break;
            }
        }

        driver.switchTo().window(parentWindow);

        driver.quit();
    }
}