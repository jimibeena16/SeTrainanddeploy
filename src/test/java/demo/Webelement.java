package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webelement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       
       driver.get("https://demoqa.com/text-box");
       
       WebElement name = driver.findElement(By.id("userName"));
       name.sendKeys("John");
       name.clear();
       name.sendKeys("David");  

       //Get text
       String text = name.getText();
       System.out.println(text);

       //Attribute
       String text1 = name.getAttribute("value");
       System.out.println(text1);


       //Validation
       System.out.println(driver.findElement(By.id("userName")).isDisplayed());
       System.out.println(driver.findElement(By.id("userName")).isEnabled());
       System.out.println(driver.findElement(By.id("userName")).isSelected()); //false

		driver.quit();
		
	}

}
