package com.seleniumAutomation.dependencies;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {

    public static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
    public static ExtentReports extent = ExtentManager.getExtent();
    public static ExtentTest createTest(String name,String testCaseType) {
        return  createTest(name, testCaseType, String.valueOf(Thread.currentThread().getId()));
    }
    public synchronized static ExtentTest getTest() {
        return extentTest.get();
    }

    public synchronized static ExtentTest createTest(String name, String testCaseType, String deviceId) {
        ExtentTest test = extent.createTest(name, testCaseType);

        if (deviceId != null && !deviceId.isEmpty())
            test.assignCategory(testCaseType);
        extentTest.set(test);
        return getTest();
    }
}
