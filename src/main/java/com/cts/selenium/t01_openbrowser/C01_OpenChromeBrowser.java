package com.cts.selenium.t01_openbrowser;

import org.openqa.selenium.chrome.ChromeDriver;

public class C01_OpenChromeBrowser {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver cd=new ChromeDriver();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        cd.close();
    }
}
