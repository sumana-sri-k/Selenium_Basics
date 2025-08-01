package com.cts.selenium.t11_assignment;

import com.cts.selenium.util.CommonUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class C24_Assignment3_SwitchFrame {
    WebDriver driver = null;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://webapps.tekstac.com/PurchaseApp/");
    }
    @Test
    public void test_way1() {
        WebElement fra = driver.findElement(By.id("iframe_heading"));
        driver.switchTo().frame(fra);
        WebElement ele = driver.findElement(By.id("heading"));
        String str = ele.getText();
        System.out.println(str);
    }
    @Test
    public void test_way2() {
        driver.switchTo().frame(driver.findElement(By.id("iframe_heading")));
        WebElement ele = driver.findElement(By.id("heading"));
        String str = ele.getText();
        System.out.println(str);
    }
    @Test
    public void test_way3() {
        driver.switchTo().frame(0);
        WebElement ele = driver.findElement(By.id("heading"));
        String str = ele.getText();
        System.out.println(str);
    }
    @Test
    public void test_way4(){
        WebDriverWait wdw = new WebDriverWait(driver,Duration.ofSeconds(120));
        wdw.pollingEvery(Duration.ofSeconds(2));
        //By using int frame locator
        wdw.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(0));
        WebElement ele=driver.findElement(By.id("heading"));
        String str=ele.getText();
        System.out.println(str);
    }
    @Test
    public void test_way5(){
        WebDriverWait wdw = new WebDriverWait(driver,Duration.ofSeconds(120));
        wdw.pollingEvery(Duration.ofSeconds(2));
        WebElement fra = driver.findElement(By.id("iframe_heading"));
        //Web element frame Locator
        wdw.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(fra));
        WebElement ele=driver.findElement(By.id("heading"));
        String str=ele.getText();
        System.out.println(str);
    }
    @Test
    public void test_way6(){
        WebDriverWait wdw = new WebDriverWait(driver,Duration.ofSeconds(120));
        wdw.pollingEvery(Duration.ofSeconds(2));
        //String frame Locator
        wdw.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("iframe_heading"));
        WebElement ele=driver.findElement(By.id("heading"));
        String str=ele.getText();
        System.out.println(str);
    }
    @Test
    public void test_way7(){
        WebDriverWait wdw = new WebDriverWait(driver,Duration.ofSeconds(120));
        wdw.pollingEvery(Duration.ofSeconds(2));
        //By Locator - here we can use all different ways by using By.methods
        wdw.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("iframe_heading")));
        WebElement ele=driver.findElement(By.id("heading"));
        String str=ele.getText();
        System.out.println(str);
    }
    @AfterMethod
    public void endit(){
        CommonUtil.sureWait(1);
        driver.close();
    }
}
