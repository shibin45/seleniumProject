package com.seleniumAutomation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.time.LocalDate;

public class DateUtility{
public void selectTodayDate(WebDriver driver) {
        LocalDate today = LocalDate.now();
        int day = today.getDayOfMonth();

        driver.findElement(By.xpath("//*[@id='top-banner']/div[2]/div/div/div/div/div/div[2]/div[1]/div[3]/div[1]/div/div/div/div[2]/div/div[2]/div[1]/div[3][not(contains(@class,'disabled'))]//*[text()='" + day + "']")).click();
        }
}
