package com.cts.selenium.miniproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Automation {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.goibibo.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(priority = 1)
    public void closePopup() {
        try {
            WebElement closeBtn = driver.findElement(By.xpath("//span[@class='logSprite icClose']"));
            closeBtn.click();
            driver.findElement(By.xpath("//p[@class='sc-jlwm9r-1 ewETUe']")).click();
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("No popup appeared.");
        }
    }

    @Test(priority = 2)
    public void clickHolidayOption()  {
        try {
            WebElement HolidayOption = driver.findElement(By.xpath("//span[@class='sc-1f95z5i-5 bjZmrz' and text()='Holidays']"));
            HolidayOption.click();
            Thread.sleep(4000);
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(tabs.get(1));
            //System.out.println(driver.getWindowHandle());
            WebElement d = driver.findElement(By.xpath("//*[@class='modalContainer']"));
            if(d.isDisplayed()){
                WebElement closePopup = driver.findElement(By.xpath("//p[@class='primaryBtnWhite border-btn font16 latoBold']"));
                closePopup.click();
            }

            Thread.sleep(4000);
            Actions a = new Actions(driver);
            a.scrollByAmount(0,1200).perform();
            List<WebElement> imgcards = driver.findElements(By.xpath("//div[@class='itemCard']"));
            //System.out.println(imgcards.size());
            imgcards.sort((af,bf) -> bf.getText().compareToIgnoreCase(af.getText()));
            if(imgcards.size() > 1){
                imgcards.get(1).click();
            }
            ArrayList<String> tabs1 = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(tabs1.get(2));

        } catch (Exception e) {
            System.out.println("Holidays option not found");
        }
    }

    @Test(priority = 3)
    public void printPlans() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Click on "BOOK @RE1" link or button
            WebElement bookRe1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='collectionList']/ul/li[3]/span[1]")));
            bookRe1.click();
            Thread.sleep(5000);

            // Wait for plans to be visible
            List<WebElement> plans = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='packageCardList']/section")));

            // Print the first 6 plans' names and prices
            for (int i = 1; i <= 3; i++) {
                for (int j = 1; j <= 2; j++) {
                    WebElement plan = plans.get(i);
                    String name = plan.findElement(By.xpath("//div[@class='packageCardList'][i]/section[j]/div/div[2]/div[1]/div[1]/p")).getText();
                    String price = plan.findElement(By.xpath("//div[@class='packageCardList'][i]/section[j]/div/div[2]/div[2]//span[@class='priceStyle']")).getText();
                    System.out.println(name + " - " + price);
                }
            }
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @AfterClass
    public void tearDown() throws InterruptedException {
        Thread.sleep(3000);
        driver.close();
        driver.quit();
    }
}
