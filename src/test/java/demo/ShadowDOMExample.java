package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDOMExample {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://practice.expandtesting.com/shadowdom");

        WebElement shadowHost = driver.findElement(By.id("shadow-host"));
        SearchContext shadowRoot =  shadowHost.getShadowRoot();
        WebElement button = shadowRoot.findElement(By.id("my-btn"));

        System.out.println(button.getText());

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", button);
        
 //((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});",button);

        Thread.sleep(2000);

        button.click();

        System.out.println("Button clicked successfully");

        driver.quit();
    }
}