package com.project.MyTestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class AutomationExcersizeTest {

    ChromeDriver driver=new ChromeDriver();
    String webUrl ="https://automationexercise.com/";

    //signup constasts
    String name="rahaf rababah";
    String email1="rahafrababaa2002@gmail.com";


    @Test (priority = 1)
    public void Signup() throws InterruptedException {
        //launch browser
        driver.get(webUrl);
        driver.manage().window().maximize();
        //navigate to signup login page
        WebElement signupbtn=driver.findElement(By.linkText("Signup / Login"));
        signupbtn.click();
           
        //fill signup form
        WebElement nameField=driver.findElement(By.name("name"));
        WebElement emailField=driver.findElement(By.cssSelector("[data-qa='signup-email']"));
        WebElement signupButton=driver.findElement(By.cssSelector("[data-qa='signup-button']"));
        
        nameField.sendKeys(name);
        Thread.sleep(1000);
        emailField.sendKeys(email1);
        Thread.sleep(1000);
        signupButton.click();

        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@class='title text-center']")));
        System.out.println("Signup form submitted");
        //complete Account details 
        
        
     

        WebElement genderRadio=driver.findElement(By.id("id_gender2"));
        genderRadio.click();
        WebElement passwordField=driver.findElement(By.id("password"));
        passwordField.sendKeys("rahaf1234");
     
        WebElement dateofbirthDay =driver.findElement(By.id("days"));
        dateofbirthDay.sendKeys("10");

        WebElement dateofbirthMonth =driver.findElement(By.id("months"));
        dateofbirthMonth.sendKeys("nov");
        WebElement dateofbirthYears =driver.findElement(By.id("years"));
        dateofbirthYears.sendKeys("2002");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");


        // Checkboxes (optional)
            WebElement newsletter =driver.findElement(By.id("newsletter"));
            newsletter.click();

            WebElement option =driver.findElement(By.id("optin"));
            option.click();
            //addres form 
            WebElement firstNameField=driver.findElement(By.id("first_name"));
            firstNameField.sendKeys("rahaf");
            WebElement lastNameField=driver.findElement(By.id("last_name")); 
            lastNameField.sendKeys("rababah");
            WebElement companyField=driver.findElement(By.id("company"));
            companyField.sendKeys("abc");
            WebElement addressField=driver.findElement(By.id("address1"));
            addressField.sendKeys("123 main st");
            WebElement address2Field=driver.findElement(By.id("address2"));
            address2Field.sendKeys("apt 4");
            WebElement countryField=driver.findElement(By.id("country"));
            countryField.sendKeys("Canada");
            WebElement stateField=driver.findElement(By.id("state"));
            stateField.sendKeys("Ontario");
            WebElement cityField=driver.findElement(By.id("city"));
            cityField.sendKeys("Toronto");
            WebElement zipcodeField=driver.findElement(By.id("zipcode"));
            zipcodeField.sendKeys("M1M1M1");
            WebElement mobileNumberField=driver.findElement(By.id("mobile_number"));
            mobileNumberField.sendKeys("0776543210 ");
            System.out.println("Account details submitted");           
            //driver.findElement(By.id("newsletter"))   .click(); // Sign up for newsletter
            //driver.findElement(By.id("optin")).click();      // Receive special offers

            //submit button
            WebElement createAccountButton=driver.findElement(By.cssSelector("[data-qa='create-account']"));
            createAccountButton.click();
            

            
            System.out.println("Account created successfully");
            

    }
    @Test (priority = 2,enabled =true)
    public void login() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@class='title text-center']")));

        //launch browser
        driver.get(webUrl);
        driver.manage().window().maximize();
        //navigate to signup login page
        WebElement loginbtn=driver.findElement(By.linkText("Signup / Login"));
        loginbtn.click();
         // Fill login credentials
        WebElement emailField=driver.findElement(By.cssSelector("[data-qa='login-email']"));
        WebElement passwordField = driver.findElement(By.name("password"));
        WebElement loginButton = driver.findElement(By.cssSelector("[data-qa='login-button']"));


        emailField.sendKeys(email1);
        Thread.sleep(1000);
        passwordField.sendKeys("rahaf1234");
        Thread.sleep(1000);
        loginButton.click();


        System.out.println("Login form submitted successfully");

    }
    
    @Test (priority = 3)
    public void DeleteAccount() throws InterruptedException {
        WebElement deleteAccountButton = driver.findElement(By.xpath("//a[contains(text(),'Delete Account')]"));
        deleteAccountButton.click();
        System.out.println("Account deleted successfully");
    }




}
