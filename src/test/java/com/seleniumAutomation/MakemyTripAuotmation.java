package com.seleniumAutomation;

import com.seleniumAutomation.Base.TestngBaseClass;
import com.seleniumAutomation.Constants.TimeConstants;
import com.seleniumAutomation.config.SpringConfig;
import com.seleniumAutomation.utils.DateUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.seleniumAutomation.utils.LocatorUtils;
import com.seleniumAutomation.utils.WaitUtils;


import java.util.List;


@ContextConfiguration(classes = SpringConfig.class)
public class MakemyTripAuotmation extends TestngBaseClass {

//    @Autowired
   private LocatorUtils locatorUtils;
    @Test
    public void verifyMakeMyTrip() throws InterruptedException {
        // Maximize the browser
        locatorUtils = new LocatorUtils();
        List<WebElement> cities=null;
        driver.navigate().to("https://www.makemytrip.com/");
        WaitUtils waitUtils = new WaitUtils(TimeConstants.SECONDS,10);
        if(locatorUtils.xpathFindElement("bannerClose").isDisplayed())
        {
           locatorUtils.xpathFindElement("bannerClose").click();
        }

        WebElement flight = locatorUtils.xpathFindElement("flight");
        flight.click();
//        boolean isWithinIframe = true;
//        try {
//            //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//iframe[@id='webklipper-publisher-widget-container-notification-frame']")));
//            isWithinIframe = driver.getWindowHandle().equals(driver.switchTo().window(driver.getWindowHandle()));
//        } catch (Exception e) {
//            // Code to be executed if the element is not found
//            // ...
//        }
//        if (!isWithinIframe) {
//            driver.switchTo().frame("webklipper-publisher-widget-container-notification-frame");
//            //By bannerWait = By.xpath("//img[@id='second-img']");
//            //wait.until(ExpectedConditions.visibilityOfElementLocated(bannerWait));
//            WebElement banner = driver.findElement(By.xpath("//img[@id='second-img']"));
//            if (banner.isDisplayed()) {
//                WebElement bannerClose = driver.findElement(By.xpath("//*[@id=\"webklipper-publisher-widget-container-notification-close-div\"]"));
//                bannerClose.click();
//            }
//            driver.switchTo().defaultContent();
//        }
        if(locatorUtils.xpathFindElement("GSTNumberMandatoryNotification").isDisplayed())
        {
            Actions actions = new Actions(driver);
            //actions.sendKeys(Keys.ESCAPE).perform();
            actions.moveByOffset(10, 10).click().perform();
        }
        WebElement fromCity = locatorUtils.xpathFindElement("fromCity");
        fromCity.click();
        //By citySearchVisibility = locatorUtils.xpathFindElement("searchCity");
        //wait.until(ExpectedConditions.visibilityOfElementLocated(citySearchVisibility));
        WebElement citySearch = locatorUtils.xpathFindElement("searchCity");
        if (citySearch.isEnabled()) {
            citySearch.sendKeys("cochin");
            waitUtils.waitUntilElementClickable(locatorUtils.getElement("cochinAirport"));
        }

        //Thread.sleep(10000);
        cities = locatorUtils.xpathFindElements("ListOfCities");
        for (WebElement selectCity : cities) {
            System.out.println(selectCity.getText());
            if (selectCity.getText().contains("Cochin International Airport Limited")) {
                selectCity.click();
                break;
            }
        }

        WebElement toCity = locatorUtils.xpathFindElement("toCity");
        toCity.click();
        citySearch = locatorUtils.xpathFindElement("searchCity");
        if(citySearch.isEnabled()){
            citySearch.sendKeys("Bengaluru");
            waitUtils.waitUntilElementClickable(locatorUtils.getElement("Bangalore"));
        }

        cities = locatorUtils.xpathFindElements("ListOfCities");
        for (WebElement selectCity : cities) {
            System.out.println(selectCity.getText());
            if (selectCity.getText().contains("Bengaluru International Airport")) {
                selectCity.click();
                break;
            }
        }

        try {
            //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@data-cy='checkin']")));
            WebElement checkInDateCalender = driver.findElement(By.xpath("//input[@data-cy='checkin']"));
            checkInDateCalender.click();
        } catch (Exception e) {

        }
        DateUtility dateUtility = new DateUtility();
        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='DayPicker-Month']/../div[1]//p[contains(text(),'24')]")));
        //WebElement checkInDay = driver.findElement(By.xpath("//div[@class='DayPicker-Month']/../div[1]//div[contains(text(),'24')]"));
        dateUtility.selectTodayDate(driver);

        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@data-cy='checkout']")));
        WebElement checkOutDateCalender = driver.findElement(By.xpath("//input[@data-cy='checkout']"));
        checkOutDateCalender.click();
        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='DayPicker-Month']/../div[1]//p[contains(text(),'24')]")));
        WebElement checkOutDay = driver.findElement(By.xpath("//div[@class='DayPicker-Month']/../div[2]//div[contains(text(),'24')]"));
        checkOutDay.click();

        String handle = driver.getWindowHandle();
        driver.switchTo().window(handle);


    }
}
