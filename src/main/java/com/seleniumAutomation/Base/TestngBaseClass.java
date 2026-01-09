package com.seleniumAutomation.Base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
//import utils.JavaUtils;
import com.seleniumAutomation.utils.Constants;
import com.seleniumAutomation.utils.TestNGListner;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.test.context.ContextConfiguration;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.Properties;

@Listeners(TestNGListner.class)
@ContextConfiguration(locations = { "classpath:spring-test-config.xml" })
public class TestngBaseClass {
    static {
        new ClassPathXmlApplicationContext("spring-test-config.xml");
    }
    public static WebDriver driver;
    public ExtentSparkReporter extentSparkReporter;
    public ExtentReports extentReports;
    public ExtentTest logger;
    public static Properties properties=null;
    public static ThreadLocal<ExtentTest> parentTest = new ThreadLocal<>();

    @BeforeTest
    public void beforeTestMethod() {
        extentSparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources");
        extentReports = new ExtentReports();
        extentReports.attachReporter(extentSparkReporter);
        extentSparkReporter.config().setTheme(Theme.DARK);
        extentReports.setSystemInfo("HostName", "Selenium");
        extentReports.setSystemInfo("Username", "shibin");
        extentSparkReporter.config().setDocumentTitle("Automation Report");
        extentSparkReporter.config().setReportName("Exercise Report");
        //properties = JavaUtils.configFileReader();
    }

    @BeforeMethod
    @Parameters("browser")
    public void invokeBrowser(@Optional("chrome")String browser, Method testMethod) {

        setupBrowser(browser);
        logger = extentReports.createTest(testMethod.getName());
//        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver.exe");
//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("start-maximized");
//        //options.addArguments("headless");
//        driver = new ChromeDriver(options);
        System.out.println(System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources");
        driver.get(Constants.urlMakeMyTrip);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
//        WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        WebElement phaseClick = webDriverWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='lnk_EntryPhaseII']//div[1]")));
//        js.executeScript("arguments[0].click();", phaseClick);
//        //phaseClick.click();
//
//        WebElement linkClick = webDriverWait.until(ExpectedConditions.elementToBeClickable(By.id("rptPhaseII_IHHLandCSC_ctl04_lnkbtn_PageLinkHeader")));
//        //linkClick.click();
//        js.executeScript("arguments[0].click();", linkClick);
//        // Instantiate a ChromeDriver class.
    }

    @AfterMethod
    public void AfterMethod(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            logger.log(Status.FAIL, MarkupHelper.createLabel(result.getName() + "-Test Case failed", ExtentColor.RED));
            logger.log(Status.FAIL, MarkupHelper.createLabel(result.getThrowable() + "-Test Case Failed-", ExtentColor.RED));
        } else if (result.getStatus() == ITestResult.SKIP) {
            logger.log(Status.SKIP, MarkupHelper.createLabel(result.getName() + "-Test Case Skipped-", ExtentColor.ORANGE));
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            logger.log(Status.PASS, MarkupHelper.createLabel(result.getName() + "-Test Case Passed-", ExtentColor.GREEN));
        }
        driver.close();
        driver.quit();
    }

    @AfterTest
    public void afterTest() {
        extentReports.flush();
    }

    public void setupBrowser(String browser) {

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }
    }
}
