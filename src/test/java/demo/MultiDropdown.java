package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultiDropdown {

    public static void main(String[] args) throws InterruptedException
    {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/select-menu");
        
        WebElement dropdown1 = driver.findElement(By.id("react-select-2-input"));
        
        dropdown1.sendKeys("Group 1, option 2");
        dropdown1.sendKeys(Keys.ENTER);
        
        Thread.sleep(3000);
        System.out.println("Option selected successfully");

        WebElement dropdown2 = driver.findElement(By.id("react-select-3-input"));
        
        dropdown2.sendKeys("Mrs.");
        dropdown2.sendKeys(Keys.ENTER);

        Thread.sleep(3000);
        System.out.println("Mrs. selected successfully");
        
        

        driver.quit();
    }
}