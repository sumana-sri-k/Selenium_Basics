package com.cts.selenium.t09_waits;

import com.cts.selenium.util.CommonUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class C19_TekstacLoadWait {
    WebDriver driver=null;
    @BeforeMethod
    public void PageLoadWait(){
        driver=new ChromeDriver();
        driver.get("https://cognizant.tekstac.com/my/");
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(120));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        //in older versions
        //driver.manage().timeouts().implicitlyWait(120, TimeUnit.SECONDS);
    }
    @Test
    public void openTekStac(){
        System.out.println("Test started");
        String linkpath="//ul[@class='nav-list']/li";
        List<WebElement> allSideLinks=driver.findElements(By.xpath(linkpath));
        System.out.println(allSideLinks.size());
        click_all_side_links:
        for(int i=1; i<=allSideLinks.size(); i++){
            String eachXpath=linkpath+"["+i+"]/a";
            System.out.println(eachXpath);
            WebElement ele=driver.findElement(By.xpath(eachXpath));

            //method1- fluent wait
            FluentWait<WebDriver> fw=new FluentWait<>(driver);
            fw.pollingEvery(Duration.ofSeconds(5));
            fw.withTimeout(Duration.ofSeconds(120));
            fw.ignoring(ElementClickInterceptedException.class);

            //Using WebDriver Wait
            FluentWait<WebDriver> fw1=new WebDriverWait(driver,Duration.ofSeconds(120));
            fw1.pollingEvery(Duration.ofSeconds(5));
            fw1.ignoring(ElementClickInterceptedException.class);

            //without using findElement() method getting the element
            WebElement element = fw.until(ExpectedConditions.elementToBeClickable(By.xpath(eachXpath)));

            //System.out.println(ele.getText());
            System.out.println(driver.getTitle());
            ele.click();

        }
        System.out.println("Test finished");
    }
    @AfterMethod
    public void closure(){
        CommonUtil.sureWait(5);
        driver.close();
    }

}
