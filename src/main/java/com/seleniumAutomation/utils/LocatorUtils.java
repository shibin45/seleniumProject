package com.seleniumAutomation.utils;

import com.seleniumAutomation.Base.TestngBaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Properties;

@Component
public class LocatorUtils {

    private static Properties properties;

    static{
        try{
            FileInputStream file = new FileInputStream("src/test/resources/locator.properties");
            properties = new Properties();
            properties.load(file);
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    public static String getLocator(String key) {
        return  properties.getProperty(key);
    }

    public WebElement xpathFindElement(String key)
    {
        String xpath = LocatorUtils.getLocator(key);
        return TestngBaseClass.driver.findElement(By.xpath(xpath));
    }

    public List<WebElement> xpathFindElements(String key)
    {
        String xpath = LocatorUtils.getLocator(key);
        return TestngBaseClass.driver.findElements(By.xpath(xpath));
    }

    public By getElement(String key){
        String xpath = LocatorUtils.getLocator(key);
        return By.xpath(xpath);

    }
}
