package com.cts.selenium.t02_openurl;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C06_OpenURLusingNavigation {
    public static void main(String[] args) {
        ChromeDriver cd=new ChromeDriver();
        WebDriver.Navigation n=cd.navigate();
        n.to("https://cognizant.tekstac.com/my/");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        n.to("https://onecognizant.cognizant.com/Welcome");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        cd.close();
    }
}
