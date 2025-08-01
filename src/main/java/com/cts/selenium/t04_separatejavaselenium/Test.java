package com.cts.selenium.t04_separatejavaselenium;

import org.openqa.selenium.WebDriver;

public class Test {
    public static void main(String[] args) {
        String bn=PropertiesFileReader.getProperty("config","browsername");
        String url=PropertiesFileReader.getProperty("config","url");
        WebDriver driver=BrowserFactory.getBrowser(bn);
        driver.get(url);
    }
}
