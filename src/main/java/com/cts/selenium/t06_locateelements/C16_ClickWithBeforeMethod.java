package com.cts.selenium.t06_locateelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class C16_ClickWithBeforeMethod {
    WebDriver driver=new ChromeDriver();
    @BeforeMethod
    public void init(){
        driver.manage().window().maximize();
        driver.get("https://webapps.tekstac.com/SeleniumApp2/Pandemic/Pandemic.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    @Test
    public void clickRadio() throws InterruptedException {
        WebElement age60_element=driver.findElement(By.xpath("//html/body/div[2]/div[10]/form/p[1]/input[1]"));
        Thread.sleep(2000);
        age60_element.click();
        Thread.sleep(2000);
        driver.close();
    }
}
