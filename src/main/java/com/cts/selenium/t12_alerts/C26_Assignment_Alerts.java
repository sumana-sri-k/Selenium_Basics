package com.cts.selenium.t12_alerts;

import com.cts.selenium.util.CommonUtil;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class C26_Assignment_Alerts {
    WebDriver driver = null;

    @BeforeClass
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://www.w3schools.com/");
    }

    @Test
    public void task(){
        WebElement search= driver.findElement(By.id("tnb-google-search-input"));
        search.sendKeys("popup");
        driver.findElement(By.id("tnb-google-search-submit-btn")).click();
        driver.findElement(By.xpath("//a/b[text()='Popup']")).click();

        Set<String> allwindows=driver.getWindowHandles();
        System.out.println(allwindows.size());
        List<String> windowsall=new ArrayList<>(allwindows);
        driver.switchTo().window(windowsall.get(1));
        System.out.println(driver.getTitle());
        driver.findElement(By.xpath("//div[@id='main']/div[6]/a[1]")).click();

        allwindows=driver.getWindowHandles();
        System.out.println(allwindows.size());
        windowsall=new ArrayList<>(allwindows);
        driver.switchTo().window(windowsall.get(2));
        System.out.println(driver.getTitle());

        driver.switchTo().frame(driver.findElement(By.id("iframeResult")));
        WebElement trybutton=driver.findElement(By.xpath("//html/body/button"));
        trybutton.click();

        Alert a=driver.switchTo().alert();
        String text=a.getText();
        a.accept();

        WebElement msg=driver.findElement(By.id("demo"));
        String t= msg.getText();
        System.out.println(t);

        driver.switchTo().window(windowsall.get(2));
        driver.findElement(By.id("runbtn")).click();

        /*FluentWait<WebDriver> fw=new FluentWait<>(driver);
        fw.pollingEvery(Duration.ofSeconds(2));
        fw.withTimeout(Duration.ofSeconds(5));
        WebElement check=fw.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo")));
        if(check.isDisplayed()){
            System.out.println("message available"+t);
        }else{
         System.out.println("no message");
       }*/

        driver.switchTo().frame(driver.findElement(By.id("iframeResult")));
        WebElement msg1=driver.findElement(By.id("demo"));
        if(msg1.isDisplayed()){
            System.out.println("message available"+t);

        }else{
            System.out.println("no message");
        }
    }

    @AfterClass
    public void endit(){
        CommonUtil.sureWait(3);
        driver.quit();
    }
}
