package com.cts.selenium.t07_selectingmultipleelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.util.*;
import java.time.Duration;

public class C17_SelectingMultipleElements {
    WebDriver driver=new ChromeDriver();
    @BeforeClass
    public void openBrowser(){
        driver.manage().window().maximize();
        driver.get("https://webapps.tekstac.com/RentaCar/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    @Test
    public void selectMultiple(){
        List<WebElement> allelements=driver.findElements(By.xpath("//tr"));
        System.out.println(allelements.size());
        for(int i=1;i<=allelements.size();i++){
            WebElement roundElement=driver.findElement(By.xpath("//tr["+i+"]/td[1]"));
            String fieldname=roundElement.getText();
            System.out.println(fieldname);
        }
    }

    @Test
    public void selectDropdownValue() throws InterruptedException {
        /*WebElement ele=driver.findElement(By.xpath("//select/option[3]"));
        ele.click();
        String fieldname=ele.getText();
        System.out.println(fieldname);
        Thread.sleep(3000);*/
        List<WebElement> allelements=driver.findElements(By.xpath("//select/option"));
        String fd="SUV";
        for(int i=1;i<=allelements.size();i++){
            WebElement roundElement=driver.findElement(By.xpath("//select/option["+i+"]"));
            String fieldname=roundElement.getText();
            if(fieldname.equalsIgnoreCase(fd)) {
                roundElement.click();
                System.out.println(fieldname);
            }
        }
        Thread.sleep(3000);
    }

    @AfterClass
    public void closeBrowser(){
        driver.close();
    }
}
