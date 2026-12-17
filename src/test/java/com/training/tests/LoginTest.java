package com.training.tests;
import com.training.pages.*;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
	
 @Test(groups={"smoke","regression"}, description="Valid login")
 public void validLogin(){
	 
	 driver.get("https://www.saucedemo.com/");
	  
     LoginPage loginPage = new LoginPage(driver);

     loginPage.login("standard_user","secret_sauce");
  
  Assert.assertTrue(new ProductsPage(driver).isDisplayed());

 }
}

