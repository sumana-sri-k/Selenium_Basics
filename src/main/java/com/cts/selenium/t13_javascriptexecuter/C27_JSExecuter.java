package com.cts.selenium.t13_javascriptexecuter;

import com.cts.selenium.util.CommonUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class C27_JSExecuter {
    WebDriver driver = null;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://webapps.tekstac.com/selenium/LOGIN_WEBPAGE/index.html");
    }

    @Test
    public void testcase(){
        WebElement mail= driver.findElement(By.id("email"));
        WebElement password= driver.findElement(By.id("pass"));
        WebElement button= driver.findElement(By.xpath("//input[@type='submit']"));

        JavascriptExecutor js=(JavascriptExecutor) driver;
        //js.executeScript("arguments[0].value='abc@gmail.com';",mail);
        js.executeScript("arguments[0].value='abc@gmail.com';arguments[1].value='pass123';arguments[2].click();",mail,password,button);

    }

    @AfterMethod
    public void endit(){
        CommonUtil.sureWait(3);
        driver.close();
    }
}
