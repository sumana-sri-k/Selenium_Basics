package com.cts.selenium.t06_locateelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class C15_LocateElement {
    @Test
    public void clickSubmit() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://webapps.tekstac.com/SeleniumApp2/Pandemic/Pandemic.html");
        By submit_id= By.id("VirusTest");
        WebElement submit_element=driver.findElement(submit_id);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        Thread.sleep(2000);
        submit_element.click();
        Thread.sleep(2000);
        driver.close();
    }

    @Test
    public void clickAge60Yes() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://webapps.tekstac.com/SeleniumApp2/Pandemic/Pandemic.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        By age60_id= By.xpath("//html/body/div[2]/div[10]/form/p[1]/input[1]");
        WebElement age60_element=driver.findElement(age60_id);
        Thread.sleep(2000);
        age60_element.click();
        Thread.sleep(2000);
        driver.close();
    }
}
