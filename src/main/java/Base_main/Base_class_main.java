


package Base_main;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Base_class_main {

    public WebDriver driver;
    public ExtentReports extent;
    public ExtentTest test;
    ExtentHtmlReporter report;

    String url = "https://parabank.parasoft.com/parabank/index.htm";

    @BeforeTest
    public void setup() {
        //  Extent Report Setup 
        report = new ExtentHtmlReporter("./report/bankreports.html");
        report.config().setDocumentTitle("Automation Testing");
        report.config().setReportName("Functional Testing - ParaBank");
        report.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(report);

        extent.setSystemInfo("Hostname", "localhost");
        extent.setSystemInfo("OS", "WINDOWS");
        extent.setSystemInfo("Tester Name", "RESHMI");
        extent.setSystemInfo("Browser", "CHROME");

        //  Browser Setup
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
    }

    @AfterMethod
    public void aftermethod(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test Case Failed : " + result.getName());
            test.log(Status.FAIL, "Test Case Failed : " + result.getThrowable());
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test Case Skipped : " + result.getName());
            test.log(Status.SKIP, "Test Case Skipped : " + result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Case Passed : " + result.getName());
        }
    }

    @AfterTest
    public void teardown() {
        extent.flush();   // saves and writes the report to file
        driver.quit();
    }
}





