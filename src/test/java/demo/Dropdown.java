package demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
        
		driver.get("https://demoqa.com/select-menu");

        // Create Select object
        Select select = new Select(driver.findElement(By.id("oldSelectMenu")));

        // Select Green (index = 2)
        select.selectByIndex(2);

        // Get selected option
        System.out.println("Selected Value : "+ select.getFirstSelectedOption().getText());

        // Get all options
        List<WebElement> options = select.getOptions();

        System.out.println("\nAll Dropdown Options:");

        for (WebElement option : options) {
            System.out.println(option.getText());
        }

        System.out.println("\nTotal Options : "+ options.size());

        driver.quit();

	}

}
