package com.cts.selenium.t01_openbrowser;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class C03_OpenHeadlessBrowser {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("open browser");
        ChromeOptions co=new ChromeOptions();
        co.addArguments("--headless=new");
        ChromeDriver cd=new ChromeDriver(co);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        cd.close();
        System.out.println("browser closed");
    }
}
