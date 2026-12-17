package demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PaginationTableDemo {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");

        String targetProduct = "Television";

        // Get all page numbers
        List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']/li"));

        int totalPages = pages.size();

        System.out.println("Total Pages = " + totalPages);

        boolean found = false;

        // Loop through each page
        for (int page = 1; page <= totalPages; page++) {

            // Click page number
            driver.findElement(By.xpath("//ul[@id='pagination']/li/a[text()='" + page + "']")).click();

            Thread.sleep(1000);

            System.out.println("\nChecking Page : " + page);

            // Get all rows from current page
            List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr"));

            // Loop through rows
            for (WebElement row : rows) {

                String productName = row.findElement(By.xpath("./td[2]")).getText();

                System.out.println(productName);

                // Check if product matches
                if (productName.equalsIgnoreCase(targetProduct)) {

                    System.out.println("\nProduct Found!");
                    System.out.println("Product Name : " + productName);
                    System.out.println("Found In Page : " + page);

                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("Product Not Found");
        }

        driver.quit();
    }
}