package com.seleniumAutomation.utils;

import com.seleniumAutomation.Base.TestngBaseClass;
import com.seleniumAutomation.Constants.TimeConstants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    WebDriverWait wait;

    public WaitUtils(TimeConstants timeFrame, int time){

        switch (timeFrame){
            case NANOS:
                wait = new WebDriverWait(TestngBaseClass.driver, Duration.ofNanos(time));
            case SECONDS :
                wait = new WebDriverWait(TestngBaseClass.driver, Duration.ofSeconds(time));
            case MILLISECONDS :
                wait = new WebDriverWait(TestngBaseClass.driver, Duration.ofMillis(time));
            case MINUTES:
                wait = new WebDriverWait(TestngBaseClass.driver, Duration.ofMinutes(time));
            default:
                break;
        }
    }

    public WebElement waitUntilElementClickable(By element){
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
}
