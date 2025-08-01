package com.cts.selenium.t04_separatejavaselenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class BrowserFactory {
    public static WebDriver getBrowser(String bn){
        WebDriver driver=null;
        switch(bn.toLowerCase()){
            case "chrome":
                driver=new ChromeDriver();
                break;
            case "edge":
                driver=new EdgeDriver();
                break;
            default:
                ChromeOptions co=new ChromeOptions();
                co.addArguments("--headless=new");
                driver=new ChromeDriver(co);
        }
        return driver;
    }
}
