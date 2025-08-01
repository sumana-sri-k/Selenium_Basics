package com.cts.selenium.t05_maximizebrowser;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class C13_ChromeMaximize {
    @Test
    public void maxBrowser() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        WebDriver.Options o=driver.manage();
        WebDriver.Window w=o.window();
        w.maximize();
        Thread.sleep(5000);
        driver.close();
    }

    @Test
    public void minBrowser() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        WebDriver.Options o=driver.manage();
        WebDriver.Window w=o.window();
        w.minimize();
        Thread.sleep(5000);
        driver.close();
    }

    @Test
    public void resizeBrowser() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        WebDriver.Options o=driver.manage();
        WebDriver.Window w=o.window();
        //Dimension d=new Dimension(500,500);
        w.setSize(new Dimension(500,500));
        Thread.sleep(5000);
        w.setSize(new Dimension(1000,1000));
        Thread.sleep(5000);
        driver.close();
    }
}
