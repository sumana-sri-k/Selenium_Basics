package com.cts.selenium.t03_filereading;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class C09_ReadfileWithUpcasting {
    public static void main(String[] args) throws InterruptedException {
        try(FileInputStream fis=new FileInputStream("testdata/config.properties");){
            Properties p=new Properties();
            p.load(fis);
            String bn=p.getProperty("browsername");
            String url=p.getProperty("url");
            WebDriver driver=null;
            if(bn.equalsIgnoreCase("Chrome")){
                driver=new ChromeDriver();
            }else if(bn.equalsIgnoreCase("Edge")){
                driver=new EdgeDriver();
            }
            driver.get(url);
            Thread.sleep(5000);
            driver.close();

        }catch(IOException e){

        }

    }
}
