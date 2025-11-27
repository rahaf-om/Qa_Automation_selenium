package com.tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Random;


public class SauceDemoTest 

{
    String myWebsite = "https://www.saucedemo.com/";
    WebDriver driver= new EdgeDriver();
    //WebDriver driver= new ChromeDriver();

    //WebDriver driver= new EdgeDriver();
    
    //login credentials
	String userName = "standard_user";
	String password = "secret_sauce";



    @BeforeTest
	public void mySetUp() {
		
		driver.get(myWebsite);
		driver.manage().window().maximize();
	}

    
	@Test(priority=1 , enabled = true)
    public void login() {
		driver.findElement(By.id("user-name")).sendKeys(userName);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.id("login-button")).click();
	}

   

    @Test(priority=2 ,enabled = true) 
    public void AddNewItem() {

        WebElement addToCartButton = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        addToCartButton.click();
    
    }



    @Test(priority=3,enabled = true)
    public void checkout() {
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();
        driver.findElement(By.id("first-name")).sendKeys("rahaf");
        driver.findElement(By.id("last-name")).sendKeys("rababah");
        driver.findElement(By.id("postal-code")).sendKeys("12345");
        driver.findElement(By.id("continue")).click();
        driver.findElement(By.id("finish")).click();

        //driver.findElement(By.id("back-to-products")).click();
        //xpath("//input[@placeholder='Name']"
        driver.findElement(By.xpath("//button[@data-test='back-to-products']")).click();
    }


    @Test(priority=4, enabled = true)
    public void AddandRemoveItem() {

        WebElement addToCartButton1 = driver.findElement(By.id("add-to-cart-sauce-labs-bike-light"));
        addToCartButton1.click();

        WebElement removeButton = driver.findElement(By.id("remove-sauce-labs-bike-light"));
        removeButton.click();
    } 
    
    @Test(priority=5, enabled = true)
    public void AddMultipleItems(){

        List <WebElement> addToCartButtons= driver.findElements(By.xpath("//button[contains(text(),'Add to cart')]"));
        for (int i=0; i<addToCartButtons.size(); i++) {
            addToCartButtons.get(i).click();

        }

    }

    @Test(priority=6, enabled = true)
    public void Remove(){

        List <WebElement> removeButtons= driver.findElements(By.xpath("//button[contains(text(),'Remove')]"));
        for (int i=0; i<removeButtons.size(); i++) {
            removeButtons.get(i).click();

        }

    }
	@AfterTest(enabled = false)
    public void AfterMyTest() throws InterruptedException {

        thread.Sleep(2000);
		driver.close();
	}


   
}
