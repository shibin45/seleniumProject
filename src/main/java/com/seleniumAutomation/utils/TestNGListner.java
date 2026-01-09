package com.seleniumAutomation.utils;

import com.seleniumAutomation.Base.TestngBaseClass;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.seleniumAutomation.dependencies.ExtentTestManager;
import com.seleniumAutomation.dependencies.ExtentManager;
import lombok.SneakyThrows;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.*;
import org.testng.annotations.ITestAnnotation;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;


public class TestNGListner implements ITestListener,IAnnotationTransformer{
    ExtentTest parent = null;
    private static final Logger LOGGER = LogManager.getLogger(TestNGListner.class);

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println(result.getMethod().getMethodName()+" TestNgListener");
        parent = ExtentTestManager.createTest(result.getMethod().getMethodName(), result.getTestContext().getName());
        TestngBaseClass.parentTest.set(parent);
        System.out.println("*** Test Suite  started ***");
        LOGGER.info("*** Test Started***");
    }

    @Override
    public void onTestSuccess(ITestResult result) {


//        String response="";
//        if(Dictionary.isKeyPresent("api_response"))
//        {
//            response = Dictionary.getValue("api_response");
//        }
//        LOGGER.info("Response : "+response);
//        LOGGER.info("*** Test Success***");
//        System.out.println("*** Test Success***");
//        //TestNGBaseClass.parentTest.set(parent);
        TestngBaseClass.parentTest.get().log(Status.PASS, MarkupHelper.createLabel(result.getName() + " - TEST CASE SUCCESS", ExtentColor.GREEN));
//        //log.info(result.getName() + " - TEST CASE SUCCESS");
        ExtentManager.getExtent().flush();


    }

    @Override
    public void onTestFailure(ITestResult result) {
        String fileName = System.getProperty("user.dir")+ File.separator+"screenshots"+ File.separator+result.getMethod().getMethodName()+System.currentTimeMillis();
        File f1 = ((TakesScreenshot)TestngBaseClass.driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(f1,new File(fileName+".png"));
            LOGGER.info("Screenshot is taken");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
//        //ExtentTest parent = ExtentTestManager.createTest(result.getMethod().getMethodName(), result.getTestContext().getName());
//        //TestNGBaseClass.parentTest.set(parent);
//        System.out.println("*** Test Fail***");
//
//        String response="";
//        if(Dictionary.isKeyPresent("api_response"))
//        {
//            response = Dictionary.getValue("api_response");
//        }

//        TestngBaseClass.parentTest.get().log(Status.FAIL, MarkupHelper.createLabel( result.getName()+ " - TEST CASE FAILED", ExtentColor.RED));
//        if(response != "")   {
//            TestNGBaseClass.parentTest.get().log(Status.FAIL, MarkupHelper.createLabel( response, ExtentColor.GREY));
//            response = "";
//        }
//        LOGGER.info("Response : "+response);
//        //TestNGBaseClass.parentTest.get().fail("<details><summary><b><font color=red>"+"Exception Occured, Click to see details"+"</font></b></summary>"+ Arrays.toString( result.getThrowable().getStackTrace()).replaceAll(",","<br>")+"</details> \n");
//        TestNGBaseClass.parentTest.get().fail("<details><summary><b><font color=red>"+"Exception Occured, Click to see details"+"</font></b></summary>"+  result.getThrowable().getMessage().replaceAll(",","<br>")+"</details> \n");
        ExtentManager.getExtent().flush();

    }

    @Override
    public void onTestSkipped(ITestResult result) {
//        //ExtentTest parent = ExtentTestManager.createTest(result.getMethod().getMethodName(), result.getTestContext().getName());
//        // TestNGBaseClass.parentTest.set(parent);
//        TestNGBaseClass.parentTest.get().log(Status.SKIP, MarkupHelper.createLabel(result.getName() + " - TEST CASE SKIPPED", ExtentColor.ORANGE));
//        //log.error(result.getName() + " - TEST CASE SKIPPED");
//        ExtentManager.getExtent().flush();
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

    }

    @Override
    public void onStart(ITestContext context) {

    }

    @SneakyThrows
    @Override
    public void onFinish(ITestContext context) {
        //String[] arguments = new String[] {"123"};
        //s3UploadAndSendReport.main(arguments);
    }

    @Override
    public void transform(ITestAnnotation iTestAnnotation, Class aClass, Constructor constructor, Method method) {
        iTestAnnotation.setRetryAnalyzer(RetryAnalyzer.class);

    }


//    private void captureScreenshot(String screenshotName) {
//        try {
//            TakesScreenshot screenshot = (TakesScreenshot) driver;
//            File source = screenshot.getScreenshotAs(OutputType.FILE);
//            Path destination = Path.of("path/to/screenshots", screenshotName + ".png");
//            Files.copy(source.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);
//            Reporter.log("Screenshot captured: " + destination.toAbsolutePath());
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
}
