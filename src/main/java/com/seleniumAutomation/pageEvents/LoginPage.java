package com.seleniumAutomation.pageEvents;

import com.seleniumAutomation.Constants.IdentifierType;
import com.seleniumAutomation.pageObjects.LoginPageElements;
import com.seleniumAutomation.utils.ElementFetch;
import org.testng.Assert;

public class LoginPage {

    ElementFetch ele = new ElementFetch();

    public void verifyIfLoginPageLoaded(){
        Assert.assertTrue(ele.getWebElements(IdentifierType.ID, LoginPageElements.username).size()>0,"ElementNotFound");
    }
    public void enterCredentials(String username, String password){
        ele.getWebElement(IdentifierType.ID, LoginPageElements.username).sendKeys(username);
        ele.getWebElement(IdentifierType.ID,LoginPageElements.password).sendKeys(password);

    }
}
