package com.tasks;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Automation_Web_Exc {


    WebDriver driver= new ChromeDriver();
    String URLWEB="https://automationexercise.com/";
    String publicEmail;


    @BeforeTest
    public void mySetUp() {
        driver.get(URLWEB);
        driver.manage().window().maximize();
        
    }

    @Test (enabled = true,invocationCount = 2)
    public void SignUpAutomation_EXC(){

        driver.navigate().to("https://automationexercise.com/signup");
        String [] usernames= {"rahaf","marwa","rababah","sara","lolo","momo","nono"};
        System.out.println(usernames.length);
        Random rand = new Random();
        int randomIndex= usernames.length;
        int randomNumber= rand.nextInt(1000);
        String randomUsername = usernames[rand.nextInt(randomIndex)]+randomNumber ;
        String email=randomUsername +"@gmail.com";
        publicEmail=email;

        WebElement NameSignUp = driver.findElement(By.xpath("//input[@placeholder='Name']"));
        NameSignUp.sendKeys(randomUsername);
        WebElement EmailField= driver.findElement(By.xpath("//input[@data-qa='signup-email']"));
        EmailField.sendKeys(email);
        WebElement signUPButton= driver.findElement(By.xpath("//button[@data-qa='signup-button']"));
        signUPButton.click();

        
    }

    @AfterTest
    public void afterMyTest() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();
    }


}
