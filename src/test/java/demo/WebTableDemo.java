package demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        // Open Application
        driver.get("https://www.w3schools.com/html/html_tables.asp");

        driver.manage().window().maximize();

        // Locate Table
        WebElement table = driver.findElement(By.id("customers"));

        System.out.println("=================================");
        System.out.println("WEB TABLE DEMO");
        System.out.println("=================================");

        // ===========================================
        // 1. Row Count
        // ===========================================
        List<WebElement> rows = table.findElements(By.tagName("tr"));

        System.out.println("\nTotal Rows = " + rows.size());

        // ===========================================
        // 2. Column Count
        // ===========================================
        List<WebElement> columns = table.findElements(By.tagName("th"));

        System.out.println("Total Columns = " + columns.size());

        // ===========================================
        // 3. Print Headers
        // ===========================================
        System.out.println("\nTable Headers:");

        for (WebElement header : columns) {
            System.out.println(header.getText());
        }

        // ===========================================
        // 4. Header Validation
        // ===========================================
        System.out.println("\nHeader Validation:");

        String[] expectedHeaders = {
                "Company",
                "Contact",
                "Country"
        };

        for (int i = 0; i < columns.size(); i++) {

            String actualHeader = columns.get(i).getText();

            if (actualHeader.equals(expectedHeaders[i])) {
                System.out.println(actualHeader + " --> PASS");
            } else {
                System.out.println(actualHeader + " --> FAIL");
            }
        }

        // ===========================================
        // 5. Print All Table Data
        // ===========================================
        System.out.println("\nAll Table Data:\n");

        List<WebElement> allRows =
                table.findElements(By.tagName("tr"));

        for (WebElement row : allRows) {

            System.out.println(row.getText());
        }

        // ===========================================
        // 6. Get Specific Cell Value
        // Row 2 Column 3
        // ===========================================
        String cellValue = driver.findElement(
                By.xpath("//table[@id='customers']/tbody/tr[2]/td[3]"))
                .getText();

        System.out.println("\nRow 2 Column 3 Value = " + cellValue);

        // ===========================================
        // 7. Print Entire First Data Row
        // ===========================================
        System.out.println("\nFirst Data Row:");

        List<WebElement> firstRow =
                driver.findElements(
                        By.xpath("//table[@id='customers']/tbody/tr[2]/td"));

        for (WebElement cell : firstRow) {

            System.out.println(cell.getText());
        }

        // ===========================================
        // 8. Dynamic Search
        // Find Country for ErnstHandel
        // ===========================================
        System.out.println("\nDynamic Search:");

        List<WebElement> tableRows =
                driver.findElements(
                        By.xpath("//table[@id='customers']/tbody/tr"));

        for (int i = 2; i <= tableRows.size(); i++) {

            String companyName = driver.findElement(
                    By.xpath("//table[@id='customers']/tbody/tr[" + i + "]/td[1]"))
                    .getText();

            if (companyName.equals("Ernst Handel")) {

                String country = driver.findElement(
                        By.xpath("//table[@id='customers']/tbody/tr[" + i + "]/td[3]"))
                        .getText();

                System.out.println("Company : " + companyName);
                System.out.println("Country : " + country);

                break;
            }
        }

        System.out.println("\nExecution Completed Successfully");

        driver.quit();
    }
}