package demo;

import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentDemoTest {

    ExtentReports extent;

    @BeforeSuite
    public void setupReport() {

        // Create Reporter
        ExtentSparkReporter spark = new ExtentSparkReporter(
                System.getProperty("user.dir")+ "/reports/ExtentReport.html");

        // Create ExtentReports Object
        extent = new ExtentReports();
        extent.attachReporter(spark);

        extent.setSystemInfo("Tester", "Automation Trainer");
        extent.setSystemInfo("Framework", "TestNG");
        extent.setSystemInfo("Language", "Java");
    }

    // TEST 1 - PASS
    @Test
    public void googleTitleTest() {

        ExtentTest test = extent.createTest("Google Title Test");

        try {

            String actual = "Google";
            String expected = "Google";

            Assert.assertEquals(actual, expected);

            test.pass("Google Title Verification Passed");

        } catch (AssertionError e) {

            test.fail("Google Title Verification Failed");
            throw e;
        }
    }

    // TEST 2 - PASS
    @Test
    public void validLoginTest() {

        ExtentTest test = extent.createTest("Valid Login Test");

        try {

            String actual = "Login Successful";
            String expected = "Login Successful";

            Assert.assertEquals(actual, expected);

            test.pass("Valid Login Test Passed");

        } catch (AssertionError e) {

            test.fail("Valid Login Test Failed");
            throw e;
        }
    }

    // TEST 3 - FAIL
  /*  @Test
    public void invalidLoginTest() {

        ExtentTest test = extent.createTest("Invalid Login Test");

        try {

            String actual = "Login Successful";
            String expected = "Login Failed";

            Assert.assertEquals(actual, expected);

            test.pass("Invalid Login Test Passed");

        } catch (AssertionError e) {

            test.fail("Invalid Login Test Failed: " + e.getMessage());
            throw e;
        }
    }

    // TEST 4 - FAIL
    @Test
    public void homepageTest() {

        ExtentTest test = extent.createTest("Homepage Verification Test");

        try {

            String actual = "Dashboard";
            String expected = "Home Page";

            Assert.assertEquals(actual, expected);

            test.pass("Homepage Verification Passed");

        } catch (AssertionError e) {

            test.fail("Homepage Verification Failed: " + e.getMessage());
            throw e;
        }
    } */

    // TEST 5 - PASS
    @Test
    public void logoutTest() {

        ExtentTest test = extent.createTest("Logout Test");

        try {

            String actual = "Logout Successful";
            String expected = "Logout Successful";

            Assert.assertEquals(actual, expected);

            test.pass("Logout Test Passed");

        } catch (AssertionError e) {

            test.fail("Logout Test Failed");
            throw e;
        }
    }

    @AfterSuite
    public void generateReport() {

        // Write all test results to HTML report
        extent.flush();

        System.out.println("Extent Report Generated Successfully!");
    }
}