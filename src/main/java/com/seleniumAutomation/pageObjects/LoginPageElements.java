package com.seleniumAutomation.pageObjects;

import com.seleniumAutomation.Base.TestngBaseClass;

public interface LoginPageElements {
    String username = TestngBaseClass.properties.getProperty("username");
    String password = TestngBaseClass.properties.getProperty("password");;
}
