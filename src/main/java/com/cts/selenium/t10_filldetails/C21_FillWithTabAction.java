package com.cts.selenium.t10_filldetails;

import com.cts.selenium.util.CommonUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.time.Duration;

public class C21_FillWithTabAction {
    WebDriver driver = null;

    @BeforeMethod
    public void PageLoadWait() {
        driver = new ChromeDriver();
        driver.get("https://webapps.tekstac.com/RentaCar/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
    }
    @Test
    //Using java
    public void javaMouseKeyboard() throws AWTException {
        WebElement ele = driver.findElement(By.id("name"));
        ele.sendKeys("Cognizant");
        Robot r=new Robot();
        r.keyPress(KeyEvent.VK_TAB);
        r.keyRelease(KeyEvent.VK_TAB);
        Actions a=new Actions(driver);
        a.sendKeys("1234455677").perform();
    }

    @Test
    /*public void filldata(){
        WebElement nameElement = driver.findElement(By.id("name"));
        nameElement.sendKeys("sumana");

        WebElement contactElement=driver.findElement(By.id("number"));
        contactElement.sendKeys("3657903211");
    }*/

    public void filldata(){
        Actions keyboard_mouse_actions = new Actions(driver);
        WebElement nameElement = driver.findElement(By.id("name"));
        nameElement.sendKeys("sumana");
        keyboard_mouse_actions.sendKeys(Keys.TAB).sendKeys("98976544578").perform();
    }

    @AfterMethod
    public void closure(){
        CommonUtil.sureWait(5);
        driver.close();
    }
}
