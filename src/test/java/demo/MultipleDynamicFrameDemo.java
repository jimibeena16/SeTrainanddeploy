package demo;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleDynamicFrameDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/frames");

        List<WebElement> frames = driver.findElements(By.tagName("iframe"));
         //frames.get(1)
        
        System.out.println("Total Frames : " + frames.size());

        String expectedText = "This is a sample page";

        for (int i = 0; i < frames.size(); i++) {

            driver.switchTo().defaultContent();

            driver.switchTo().frame(i);

            String frameText = driver.findElement(By.id("sampleHeading")).getText();

            System.out.println("Frame " + i + " Text : " + frameText);

            if (frameText.contains(expectedText)) {
                System.out.println("Required Frame Found at Index : " + i);
                break;
            }
        }

        driver.quit();
    }
}