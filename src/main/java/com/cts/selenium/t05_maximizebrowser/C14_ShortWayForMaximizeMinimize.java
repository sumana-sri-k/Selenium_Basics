package com.cts.selenium.t05_maximizebrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class C14_ShortWayForMaximizeMinimize {
    @Test
    public void maxBrowser() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        Thread.sleep(5000);
        driver.close();
    }
}
