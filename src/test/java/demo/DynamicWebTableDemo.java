package demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicWebTableDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        // Open Application
        driver.get("https://testautomationpractice.blogspot.com/");

        // Maximize Browser
        driver.manage().window().maximize();

        // Get Total Rows
        List<WebElement> rows =
                driver.findElements(By.xpath("//table[@id='taskTable']/tbody/tr"));

        System.out.println("Total Rows = " + rows.size());

        // Get Total Columns
        List<WebElement> columns =
                driver.findElements(By.xpath("//table[@id='taskTable']/thead/tr/th"));

        System.out.println("Total Columns = " + columns.size());

        System.out.println("\n===== TABLE DATA =====");

        // Print Entire Table
        for (WebElement row : rows) {
            System.out.println(row.getText());
        }
        
                
        System.out.println("\n===== REQUIRED VALUES =====");

        String chromeCPU = "";
        String firefoxMemory = "";

        for (WebElement row : rows) {

            List<WebElement> cells = row.findElements(By.tagName("td"));

            String processName = cells.get(0).getText();

            if (processName.equalsIgnoreCase("Chrome")) {
                chromeCPU = cells.get(3).getText(); // CPU Column
            }

            if (processName.equalsIgnoreCase("Firefox")) {
                firefoxMemory = cells.get(1).getText(); // Memory Column
            }
        }

        System.out.println("CPU Load of Chrome = " + chromeCPU);
        System.out.println("Memory Size of Firefox = " + firefoxMemory);


        driver.quit();
    }
}