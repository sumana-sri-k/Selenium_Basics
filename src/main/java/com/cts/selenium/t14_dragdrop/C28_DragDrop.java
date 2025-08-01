package com.cts.selenium.t14_dragdrop;

import com.cts.selenium.util.CommonUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class C28_DragDrop {
    WebDriver driver = null;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://webapps.tekstac.com/OnlineShopping/");
    }
    @Test
    public void testcase1(){
        WebElement from = driver.findElement(By.xpath("//div[@id='draggable1']"));
        WebElement to = driver.findElement(By.xpath("//div[@id='droppable']"));
        Actions a=new Actions(driver);
        a.dragAndDrop(from,to).perform();
    }
    @Test
    public void testcase2(){
        WebElement from = driver.findElement(By.xpath("//div[@id='draggable2']"));
        WebElement to = driver.findElement(By.xpath("//div[@id='droppable']"));
        Actions a=new Actions(driver);
        a.dragAndDrop(from,to).perform();
    }

    @AfterMethod
    public void endit(){
        CommonUtil.sureWait(5);
        driver.quit();

    }
}
