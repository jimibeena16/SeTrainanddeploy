package com.training.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPageDynamic {

    WebDriver driver;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    WebElement backpackAddButton;

    @FindBy(className = "shopping_cart_link")
    WebElement cartIcon;

    public ProductsPageDynamic(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // CASE 1: Add specific product
    public void addBackpack() {
        backpackAddButton.click();
    }

    // CASE 2: Add product dynamically
    public void addProduct(String productName) {

      // WebElement addButton = driver.findElement(
    	//	        By.xpath(
    	//	            "//div[contains(@class,'inventory_item')]" +
    	//	            "[.//div[contains(@class,'inventory_item_name') " +
    	//	            "and text()='" + productName + "']]" +  "//button")
    	//	    ); 
    	WebElement addButton = driver.findElement(
    		    By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button")
    		);
    	 addButton.click();
    }

    // Open cart
    public void openCart() {

        cartIcon.click();
    }
}
