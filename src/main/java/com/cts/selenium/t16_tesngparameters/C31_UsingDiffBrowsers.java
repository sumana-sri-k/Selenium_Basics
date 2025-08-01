package com.cts.selenium.t16_tesngparameters;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class C31_UsingDiffBrowsers {
    @Parameters({"url"})
    @BeforeMethod
    public void start(String appurl){
        System.out.println("Open chrome");
        System.out.println("Maximize");
        System.out.println("wait");
        System.out.println("Open url"+appurl);;
    }
    @Test
    public void test1(){
        System.out.println("Browser");
    }
    @Test
    public void test2(){
        System.out.println("Browser");
    }
    @AfterMethod
    public void closure(){
        System.out.println("Close Browser");
    }
}
