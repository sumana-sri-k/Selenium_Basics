package com.cts.selenium.t01_openbrowser;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class C02_OpenEdgeBrowser {
    public static void main(String[] args) throws InterruptedException {
        EdgeDriver ed=new EdgeDriver();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        ed.close();
    }
}
