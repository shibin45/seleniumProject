package com.seleniumAutomation.dependencies;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    public static ExtentReports extent;

    public synchronized static ExtentReports getExtent() {
        if (extent == null) {
            extent = new ExtentReports();
            extent.attachReporter(getHtmlReporter());
/*			if (System.getenv("ExtentX").equalsIgnoreCase("true")) {
        extent.attachReporter(getExtentXReporter());
			}*/
//            extent.setSystemInfo("Selenium Java Version", "2.53.0");
            extent.setSystemInfo("Environment", System.getProperty("serverName"));
            extent.setSystemInfo("Build", "x.x.x");

        }

        return extent;
    }

    private static ExtentSparkReporter getHtmlReporter() {
        ExtentSparkReporter htmlReporter = new ExtentSparkReporter("report/api-reports.html");


        // report title
//        String documentTitle = prop.getProperty("documentTitle", "aventstack - Extent");
        htmlReporter.config().setDocumentTitle("MakeMyTrip  Automation Report");
        htmlReporter.config().setReportName("MakeMyTrip Automation Report");
        htmlReporter.config().setTheme(Theme.STANDARD);
        return htmlReporter;
    }
}
