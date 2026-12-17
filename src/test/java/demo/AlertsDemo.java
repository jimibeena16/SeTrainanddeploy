package demo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://demoqa.com/alerts");

        // =========================================
        // 1. Simple Alert
        // =========================================
        driver.findElement(By.id("alertButton")).click();

        Alert simpleAlert = driver.switchTo().alert();

        System.out.println("Simple Alert Text: " + simpleAlert.getText());

        simpleAlert.accept();

        // =========================================
        // 2. Confirmation Alert
        // =========================================
        driver.findElement(By.id("confirmButton")).click();

        Alert confirmAlert = driver.switchTo().alert();

        System.out.println("Confirm Alert Text: " + confirmAlert.getText());

        confirmAlert.dismiss();

        System.out.println(driver.findElement(By.id("confirmResult")).getText());

        // =========================================
        // 3. Prompt Alert
        // =========================================
        driver.findElement(By.id("promtButton")).click();

        Alert promptAlert = driver.switchTo().alert();

        System.out.println("Prompt Alert Text: " + promptAlert.getText());

        promptAlert.sendKeys("Hello");

        promptAlert.accept();

        System.out.println(driver.findElement(By.id("promptResult")).getText());

        driver.quit();
    }
}