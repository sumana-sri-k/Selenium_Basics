package com.cts.selenium.t08_dropdownselect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class C18_SelectClass {
    WebDriver driver=null;
    @BeforeMethod
    public void init(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://webapps.tekstac.com/RentaCar/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));

    }
    @Test
    public void SelectByIndex(){
        WebElement dd=driver.findElement(By.id("cartype"));
        Select carselect = new Select(dd);
        carselect.selectByIndex(1);
    }
    @Test
    public void SelectByValue(){
        WebElement dd=driver.findElement(By.id("cartype"));
        Select carselect = new Select(dd);
        carselect.selectByValue("Premium");
    }
    @Test
    public void SelectByVisible(){
        WebElement dd=driver.findElement(By.id("cartype"));
        Select carselect = new Select(dd);
        carselect.selectByVisibleText("SUV");
    }
    //Method - 2
    @Test
    public void IterativeSelect(){
        WebElement dd=driver.findElement(By.id("cartype"));
        Select carselect = new Select(dd);
        List<WebElement> allDropdownValues = carselect.getOptions();
        for(int i=0; i< allDropdownValues.size(); i++){
            WebElement eachOption = allDropdownValues.get(i);
            if(eachOption.getText().equals("SUV")){
                eachOption.click();
                break;
            }
        }
    }
    //Method - 3
    @Test
    public void thirdApproach(){
        WebElement dd=driver.findElement(By.id("cartype"));
        Select carselect = new Select(dd);
        List<WebElement> allDropdownValues=driver.findElements(By.xpath("//select[@id='cartype']/option"));
        allDropdownValues.stream().filter(eachElement -> eachElement.getText().equals("SUV")).findFirst().get().click();
    }
    @AfterMethod
    public void closebrowser() throws InterruptedException {
        Thread.sleep(5000);
        driver.close();
    }

}
