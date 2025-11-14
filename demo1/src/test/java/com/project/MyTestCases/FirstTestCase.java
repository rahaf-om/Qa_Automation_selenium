package com.project.MyTestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FirstTestCase {


        WebDriver driver=new ChromeDriver();
        String Url="https://www.saucedemo.com/";
        String Url2 ="https://amazon.com";

        String username="standard_user";
        String password="secret_sauce";


        //checkout constasts 
        String firstName="rahaf";
        String lastName="rababah";
        String postalCode="123456";



        @BeforeTest
        public void setup() throws InterruptedException {
            driver.get(Url);
            driver.manage().window().maximize();
            Thread.sleep(2000);
            //driver.get(Url2);
            //driver.manage().window().minimize();
            //driver.navigate().to(Url);
            //driver.manage().window().maximize();
        }

        @Test (priority = 1)
        public void login() throws InterruptedException {

            WebElement usernameField=driver.findElement(By.id("user-name"));
            WebElement passwordField=driver.findElement(By.id("password"));;
            WebElement loginButton=driver.findElement(By.id("login-button"));;
            usernameField.sendKeys(username);
            passwordField.sendKeys(password);
            loginButton.click();
            System.out.println("Login Successful");
            Thread.sleep(3000);

        }

        @Test (priority = 2 )
        public void AddToCart()throws InterruptedException {

            Thread.sleep(3000);
            WebElement addToCartButton=driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
            addToCartButton.click();
            System.out.println("Item added to cart");
            WebElement Blackcart=driver.findElement(By.id("add-to-cart-sauce-labs-bike-light"));
            Blackcart.click();
            System.out.println("second Item added to cart");
            


        }

        @Test (priority = 3)
        public void Checkout() throws InterruptedException {
            driver.navigate().to("https://www.saucedemo.com/cart.html");
            WebElement checkoutButton=driver.findElement(By.id("checkout"));
            checkoutButton.click();
            WebElement firstNameField=driver.findElement(By.id("first-name"));
            WebElement lastNameField=driver.findElement(By.id("last-name"));
            WebElement postalCodeField=driver.findElement(By.id("postal-code"));
            WebElement continueButton=driver.findElement(By.id("continue"));

            firstNameField.sendKeys(firstName);
            lastNameField.sendKeys(lastName);
            postalCodeField.sendKeys(postalCode);
            continueButton.click();
            Thread.sleep(2000);
            System.out.println("Checkout information submitted");
            

            WebElement finishButton=driver.findElement(By.id("finish"));
            finishButton.click();
            System.out.println("Checkout completed successfully");
            System.out.println(firstName+" "+lastName+" "+postalCode);
            

        }

        
        @AfterTest
        public void teardown()throws InterruptedException {

            Thread.sleep(4000);
            driver.quit();
        }




}
