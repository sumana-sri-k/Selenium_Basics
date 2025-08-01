package com.cts.selenium.t11_assignment;

import com.cts.selenium.util.CommonUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class C23_Assignment2_SwitchWindow {
    WebDriver driver = null;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://webapps.tekstac.com/PurchaseApp/");
    }

    @Test
    public void switchtab(){

        WebElement we = driver.findElement(By.xpath("//tr[2]/td[3]"));
        String n = we.getText();
        System.out.println(n);

        WebElement ws = driver.findElement(By.linkText("Computer"));
        ws.click();

        Set<String> allwindows = driver.getWindowHandles();
        System.out.println(allwindows.size());
        List<String> windowsall = new ArrayList<>(allwindows);
        System.out.println(driver.getTitle());
        driver.switchTo().window(windowsall.get(1));
        System.out.println(driver.getTitle());

        WebElement waa = driver.findElement(By.xpath("//h2/preceding-sibling::h3[normalize-space()='Price']"));
        String amount1 = waa.getText();
        String amount2 = amount1.split(" ")[1].replaceAll(",","");
        System.out.println(amount2);

        Assert.assertEquals(n,amount2);

        driver.close();
        driver.switchTo().window(windowsall.get(0));
        System.out.println(driver.getTitle());
    }

    @AfterMethod
    public void endit(){
        CommonUtil.sureWait(10);
        driver.close();
    }
}
