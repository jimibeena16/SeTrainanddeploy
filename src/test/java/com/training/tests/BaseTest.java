package com.training.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import utils.DriverFactory;

public class BaseTest {
	
 protected WebDriver driver;
 
 @BeforeMethod 
 public void setUp(){ 
	 driver = DriverFactory.getDriver();
	 driver.manage().window().maximize(); 
	 }
 
 @AfterMethod 
 public void tearDown(){
	 if(driver!=null) {
		 driver.quit();
	 }
   }
	 
}