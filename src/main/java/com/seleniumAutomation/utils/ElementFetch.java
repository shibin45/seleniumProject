package com.seleniumAutomation.utils;

import com.seleniumAutomation.Base.TestngBaseClass;
import com.seleniumAutomation.Constants.IdentifierType;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


import java.util.List;

public class ElementFetch {
    public WebElement getWebElement(IdentifierType identifierType, String identifierValue) {
        switch (identifierType) {
            case XPATH:
                return TestngBaseClass.driver.findElement(By.xpath(identifierValue));
            case CSS:
                return TestngBaseClass.driver.findElement(By.cssSelector(identifierValue));
            case ID:
                return TestngBaseClass.driver.findElement(By.id(identifierValue));
            default:
                return null;
        }
    }

    public List<WebElement> getWebElements(IdentifierType identifierType, String identifierValue) {
        switch (identifierType) {
            case XPATH:
                return TestngBaseClass.driver.findElements(By.xpath(identifierValue));
            case CSS:
                return TestngBaseClass.driver.findElements(By.cssSelector(identifierValue));
            case ID:
                return TestngBaseClass.driver.findElements(By.id(identifierValue));
            default:
                return null;
        }
    }
}
