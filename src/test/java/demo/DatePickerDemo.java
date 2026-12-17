package demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePickerDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demoqa.com/date-picker");

        // 1. Click date input
        WebElement dateInput = driver.findElement(By.id("datePickerMonthYearInput"));

        dateInput.click();

        // 2. Select Year
        WebElement yearDropdown = driver.findElement(By.className("react-datepicker__year-select"));

        Select year = new Select(yearDropdown);
        year.selectByVisibleText("2026");

        // 3. Select Month
        WebElement monthDropdown =driver.findElement(By.className("react-datepicker__month-select"));

        Select month = new Select(monthDropdown);
        month.selectByVisibleText("December");

        // 4. Select Day
       // WebElement day = driver.findElement(By.xpath("//div[contains(@class,'react-datepicker__day') " + "and text()='25']"));
        WebElement day = driver.findElement(
                By.xpath("//div[contains(@class,'react-datepicker__day') " +
                         "and not(contains(@class,'react-datepicker__day--outside-month')) " +
                         "and text()='25']"));

        day.click();

        // 5. Get selected value
        String selectedDate = dateInput.getAttribute("value");

        System.out.println("Selected Date: " + selectedDate);

        driver.quit();
    }
}
