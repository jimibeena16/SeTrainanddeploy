package testNGtests;

import org.testng.annotations.Test;

public class TestNGDependency {

    @Test
    public void login() {
        System.out.println("Login Successful");
    }

    @Test(dependsOnMethods = "login")
    public void searchProduct() {
        System.out.println("Searching Product");
    }
  
}