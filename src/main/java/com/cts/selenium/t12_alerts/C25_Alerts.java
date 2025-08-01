package com.cts.selenium.t12_alerts;

import com.cts.selenium.util.CommonUtil;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class C25_Alerts {
    WebDriver driver = null;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_confirm");
    }

    @Test
    public void alertAccept(){
        driver.switchTo().frame(driver.findElement(By.id("iframeResult")));
        WebElement trybutton=driver.findElement(By.xpath("//html/body/button"));
        trybutton.click();

        Alert a=driver.switchTo().alert();
        String text=a.getText();
        a.accept();
    }

    @Test
    public void alertDismiss(){
        driver.switchTo().frame(driver.findElement(By.id("iframeResult")));
        WebElement trybutton=driver.findElement(By.xpath("//html/body/button"));
        trybutton.click();

        Alert a=driver.switchTo().alert();
        String text=a.getText();
        a.dismiss();
    }

    @AfterMethod
    public void endit(){
        CommonUtil.sureWait(3);
        driver.close();
    }
}
