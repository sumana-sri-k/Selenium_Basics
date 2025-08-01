package com.cts.selenium.t11_assignment;

import com.cts.selenium.util.CommonUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.awt.*;
import java.time.Duration;

public class C22_Assignment1 {
    WebDriver driver = null;

    @BeforeMethod
    public void init(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(120));
        driver.get("https://webapps.tekstac.com/PurchaseApp/");
    }

    @Test
    public void testcase1() throws InterruptedException {
        WebElement w = driver.findElement(By.id("ComputerCheck"));
        w.click();
        WebElement ws = driver.findElement(By.id("errormsg"));

        if (ws.isEnabled()) {
            System.out.println("Checkbox not selected");
        } else {
            System.out.println("Checkbox is selected");
        }


        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.TAB).sendKeys(Keys.TAB).perform();
        actions.sendKeys("3").perform();

        actions.keyDown(Keys.SHIFT).sendKeys(Keys.TAB).perform();
        actions.sendKeys(Keys.TAB).keyUp(Keys.SHIFT).perform();

        if (ws.isEnabled()) {
            System.out.println("is enabled");
        } else {
            System.out.println("disabled");
        }

        actions.sendKeys(Keys.SPACE).perform();

        WebElement wa = driver.findElement(By.id("show"));

        if (wa.isSelected()) {
            System.out.println("is selected");
        } else {
            System.out.println("not selected");
        }

        wa.click();
    }

    @Test
    public void finaltest() throws AWTException, InterruptedException {
        // Click the radio button to trigger the message
        driver.findElement(By.id("show")).click();

        // Wait for the message to appear
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("showOrHide")));

        // Check if message is displayed
        if (message.isDisplayed()) {
            System.out.println("Yes, it is showing");
        } else {
            System.out.println("No, it is not showing");
        }

        // Wait for the message to disappear
        boolean isMessageGone = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("showOrHide")));

        // Check if message has disappeared
        if (isMessageGone) {
            System.out.println("No, it is not showing (disappeared)");
        } else {
            System.out.println("Yes, it is still showing");
        }
    }


    @AfterMethod
    public void endit(){
        CommonUtil.sureWait(10);
        driver.close();
    }
}
