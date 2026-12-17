package demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeyboardActionsDemo {

    public static void main(String[] args) throws InterruptedException {

        // Launch Browser
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open DemoQA Text Box Page
        driver.get("https://demoqa.com/text-box");

        // Current Address Text Area
        WebElement currentAddress = driver.findElement(By.id("currentAddress"));

        currentAddress.sendKeys("Trivandrum, Kerala");

        // Select All
        currentAddress.sendKeys(Keys.CONTROL, "a"); //ctrl + A (select all)
        // currentAddress.sendKeys(Keys.CONTROL, "A"); //ctrl + shift + A

        // Copy
        currentAddress.sendKeys(Keys.CONTROL, "c");

        // Move to Permanent Address Field
        currentAddress.sendKeys(Keys.TAB);

        // Active element after TAB
        WebElement permanentAddress =  driver.switchTo().activeElement();

        // Paste
        permanentAddress.sendKeys(Keys.CONTROL, "v");

        // Validation
        String currentValue =  currentAddress.getAttribute("value");

        String permanentValue = permanentAddress.getAttribute("value");

        System.out.println("Current Address  : " + currentValue);
        System.out.println("Permanent Address: " + permanentValue);

        if(currentValue.equals(permanentValue))
        {
            System.out.println("PASS - Copy Paste Successful");
        }
        else
        {
            System.out.println("FAIL - Copy Paste Failed");
        }

        Thread.sleep(3000);

        driver.quit();
    }
}