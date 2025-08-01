package com.cts.selenium.t04_separatejavaselenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFileReader {
    public static String getProperty(String filename,String key){
        String ans="";
        try(FileInputStream fis=new FileInputStream("testdata/"+filename+".properties")){
            Properties p=new Properties();
            p.load(fis);
            ans=p.getProperty(key);
        }catch(IOException e){

        }
        return ans;
    }
}
