package com.cts.selenium.t15_lexicographicalorder;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class C29_LexicographicalOrder {
    @BeforeMethod
    public static void main(String[] args) {
        System.out.println("main");
    }
    @Test
    public void test1(){
        System.out.println("test1");
    }
    @Test
    public void test2(){
        System.out.println("test2");
    }
    @AfterMethod
    public void closeure(){
        System.out.println("end");
    }
}
