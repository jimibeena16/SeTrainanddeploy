package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFramesDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/nestedframes");
        driver.manage().window().maximize();

        // Switch to Parent Frame
        WebElement parentFrame = driver.findElement(By.id("frame1"));
        driver.switchTo().frame(parentFrame);
        
        //driver.switchTo().frame("frame1"); -- frame by id
       // driver.switchTo().frame(0); -- frame by index

        // Read Parent Frame Text
        WebElement parentText =  driver.findElement(By.tagName("body"));

        System.out.println("Parent Frame Text: "+ parentText.getText());

        // Switch to Child Frame - first index
        WebElement childFrame = driver.findElement(By.tagName("iframe"));
        driver.switchTo().frame(childFrame);
       // driver.switchTo().frame(0);

        // Read Child Frame Text
        WebElement childText = driver.findElement(By.tagName("p"));

        System.out.println("Child Frame Text: " + childText.getText());
        
        // Come out of the frame and return to main page
        driver.switchTo().defaultContent();

        driver.quit();
    }
}
