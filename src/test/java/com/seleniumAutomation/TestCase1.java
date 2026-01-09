package com.seleniumAutomation;

import com.seleniumAutomation.Base.TestngBaseClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;
import com.seleniumAutomation.pageEvents.LoginPage;
import com.seleniumAutomation.utils.ElementFetch;
//import utils.JavaUtils;
import com.seleniumAutomation.utils.TestNGListner;

public class TestCase1 extends TestngBaseClass {
    private static final Logger LOGGER = LogManager.getLogger(TestNGListner.class);


    ElementFetch ele = new ElementFetch();
    LoginPage loginPage = new LoginPage();

    @Test(dataProvider = "dataProvider")
    public void sampleMethodeForEnteringCredentials(Object username,Object password){
        System.out.println("this is in the test method"+username+":"+password);
        loginPage.verifyIfLoginPageLoaded();
        loginPage.enterCredentials(username.toString(),password.toString());

    }

//    @DataProvider(name = "dataProvider")
//    public Object[][] getData() throws IOException {
////        return JavaUtils.getJsonData(3,3);
//        return
//   }
}
