package com.cts.selenium.miniproject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class MiniProject {
    WebDriver driver;
    String baseUrl="https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=9092034781531208943&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9062140&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1";

    @BeforeClass
    public void start(){
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.manage().window().maximize();
        driver.get(baseUrl);
    }

    @Test
    public void search(){
        driver.findElement(By.xpath("//*[@id='twotabsearchtextbox']")).sendKeys("mobile smartphones under 30000");
        //driver.findElement(By.xpath("//*[@id='nav-search-submit-button']")).click();
        Actions a=new Actions(driver);
        a.sendKeys(Keys.ENTER).perform();
        String title=driver.getTitle();
        String expectedTitle="Amazon.in : mobile smartphones under 30000";
        //Assert.assertEquals(title,expectedTitle,"Title of the page not matching");
        if(title.equals(expectedTitle)){
            System.out.println("redirected to right page");
        }else{
            System.out.println("Title of the page not matching");
        }
    }

    @Test
    public void validate() throws InterruptedException {
        String result=driver.findElement(By.xpath("//span[contains(text(),'results for')]")).getText();
        String search=driver.findElement(By.xpath("/html/body/div[1]/div[1]/span/div/h1/div/div[1]/div/div/div[2]/h2/span[3]")).getText();
        //Thread.sleep(3000);
        if((result.matches("^1-\\d+ of over \\d+(,\\d+)* results for")) && (search.equals("\"mobile smartphones under 30000\""))){
            System.out.println("String valid");
        }else{
            System.out.println("String Invalid");
        }
    }

    @Test
    public void sort(){
        driver.findElement(By.xpath("//*[@id='a-autoid-0-announce']")).click();
        List<WebElement> sortoptions=driver.findElements(By.xpath("//ul[@role='listbox' and @class='a-nostyle a-list-link']/li"));
        System.out.println(sortoptions.size());
        driver.findElement(By.linkText("Newest Arrivals")).click();
        String sortText=driver.findElement(By.xpath("//span[@class='a-dropdown-prompt']")).getText();
        String expectedSortText="Newest Arrivals";
        //Assert.assertEquals(sortText,expectedSortText,"Not Sorted as Newest Arrivals");
        if(sortText.equals(expectedSortText)){
            System.out.println("Sorted right");
        }else{
            System.out.println("Not Sorted as Newest Arrivals");
        }
    }

    @AfterClass
    public void end() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }
}
