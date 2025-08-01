package com.cts.selenium.t03_filereading;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class C08_ReadingFile {
    public static void main(String[] args) throws InterruptedException {
        try( FileInputStream fis=new FileInputStream("testdata/config.properties");){
            Properties p=new Properties();
            p.load(fis);
            String bn=p.getProperty("browsername");
            String url=p.getProperty("url");
            if(bn.equalsIgnoreCase("Chrome")){
                ChromeDriver cd=new ChromeDriver();
                cd.get(url);
                Thread.sleep(5000);
                cd.close();
            }else if(bn.equalsIgnoreCase("Edge")){
                EdgeDriver ed=new EdgeDriver();
                ed.get(url);
                Thread.sleep(5000);
                ed.close();
            }


        }catch(IOException e){

        }

    }
}
