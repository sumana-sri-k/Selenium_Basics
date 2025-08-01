package com.cts.selenium.t16_tesngparameters;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class C30_TestNGParameters {
    @Parameters({"url","br"})
    @BeforeMethod
    public void init(String aurl,String brow){
        System.out.println("step1- open browser: "+brow);
        System.out.println("step2- url: "+aurl);
        System.out.println("step2- maximize");
        System.out.println("step 3 - implicitlywait");
    }

    @Test
    public void test1(){
        System.out.println("actual test1");
    }

    @Test
    public void test2(){
        System.out.println("Actual test2");
    }

    @AfterMethod
    public void closure(){
        System.out.println("close browser");
    }
}
