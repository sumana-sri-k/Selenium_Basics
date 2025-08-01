package com.cts.selenium.t02_openurl;

import org.openqa.selenium.chrome.ChromeDriver;

public class C05_OpenURLs {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver cd=new ChromeDriver();
        cd.get("https://onecognizant.cognizant.com/Welcome");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        cd.get("https://cognizant.tekstac.com/my/");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        cd.close();
    }
}
