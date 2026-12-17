package demo;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDOMJSOnly {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://practice.expandtesting.com/shadowdom");

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
             "document.querySelector('#shadow-host')" +
            ".shadowRoot.querySelector('#my-btn').click();"
        );

        System.out.println("Shadow Button clicked successfully");

        driver.quit();
    }
}