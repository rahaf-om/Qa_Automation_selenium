package com.projcet.TestCases ;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class FirstTestClass {

    WebDriver driver =new ChromeDriver();
    String website="saucedemo.com";

    @BeforeTest
    public void setup() {

        System.out.println("Setting up before tests...");
    }

    @Test 
    public void firstTest() {
        System.out.println("This is the first test case.");
    }


    @AfterTest
    public void teardown() {
        driver.quit();
        System.out.println("Tearing down after tests...");
    }




}
