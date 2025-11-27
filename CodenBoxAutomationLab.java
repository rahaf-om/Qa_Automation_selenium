package com.tasks;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CodenBoxAutomationLab {

    WebDriver driver= new ChromeDriver();
    String URLcodenBox ="https://codenboxautomationlab.com/practice/";

    @BeforeTest
    public void mySetUp() {
        driver.get(URLcodenBox);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));

    }

    @Test(priority = 1, enabled = true,invocationCount = 3)
            public void RadioButton(){
                    driver.findElement(By.id("radio-btn-example")).click();
                    List <WebElement> ALLRadioButtons=driver.findElements(By.name("radioButton"));
                    Random rand = new Random();
                    ALLRadioButtons.get(rand.nextInt(ALLRadioButtons.size())).click();


             }

    @Test(priority = 2, enabled = true)
    public void DynamicDropdown() throws InterruptedException 
        {
            String [] countries = {"India", "United States of America", "Canada", "Australia", "Germany","Jordan"};
            Random rand = new Random();
            String randomCountry = countries[rand.nextInt(countries.length)];
            driver.findElement(By.id("autocomplete")).sendKeys(randomCountry);
            Thread.sleep(2000);
            driver.findElement(By.id("autocomplete")).sendKeys(Keys.chord(Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ENTER));

        
        }

        @Test(priority =3 ,enabled = true,invocationCount = 3)
        public void Static_Drop_Down(){

            WebElement ele=driver.findElement(By.id("dropdown-class-example"));//dtermine div 
            int number_of_option=ele.findElements(By.tagName("option")).size();// count number of options 
            Select myselector =new Select(ele);
            Random rand =new Random();
            int randomIndex = rand.nextInt(1,number_of_option);//select is excluded 
            myselector.selectByIndex(randomIndex);


        }
        }

    







