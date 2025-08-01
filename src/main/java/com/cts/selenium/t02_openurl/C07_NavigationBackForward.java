package com.cts.selenium.t02_openurl;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C07_NavigationBackForward {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver cd=new ChromeDriver();
        WebDriver.Navigation n=cd.navigate();
        n.to("https://onecognizant.cognizant.com/Welcome");
        Thread.sleep(5000);
        System.out.println("teckstack open");
        n.to("https://cognizant.tekstac.com");
        Thread.sleep(5000);
        System.out.println("onec open");

        n.back();
        Thread.sleep(5000);
        System.out.println("back to tecstak");
        n.forward();
        Thread.sleep(5000);
        System.out.println("forward to one c");
        cd.close();
    }
}
