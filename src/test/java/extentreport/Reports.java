package extentreport;


	import java.io.File;

	import org.testng.ITestContext;
	import org.testng.ITestListener;
	import org.testng.ITestResult;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.ExtentTest;
	import com.aventstack.extentreports.Status;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
	import com.aventstack.extentreports.reporter.configuration.Theme;

	public class Reports implements ITestListener {

	    public static ExtentReports extent;
	    public static ExtentTest test;
@BeforeTest
	    @Override
	    public void onStart(ITestContext context) {

	        new File("./Reports").mkdirs();

	        ExtentSparkReporter reporter =
	                new ExtentSparkReporter(
	                "./Reports/VarmukilAutomationReport.html");

	        reporter.config().setDocumentTitle("Automation Report");
	        reporter.config().setReportName("Varmukil Functional Testing");
	        reporter.config().setTheme(Theme.DARK);

	        extent = new ExtentReports();
	        extent.attachReporter(reporter);

	        extent.setSystemInfo("Host Name", "LocalHost");
	        extent.setSystemInfo("OS", "Windows 11 Pro");
	        extent.setSystemInfo("Tester Name", "Arathy M");
	        extent.setSystemInfo("Browser Name", "Edge");
	    }

	    @Override
	    public void onTestStart(ITestResult result) {

	        test = extent.createTest(result.getName());
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {

	        test.log(Status.PASS,
	                "Test case passed: " + result.getName());
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {

	        test.log(Status.FAIL,
	                "Test case failed: " + result.getName());

	        test.log(Status.FAIL, result.getThrowable());
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {

	        test.log(Status.SKIP,
	                "Test case skipped: " + result.getName());
	    }

	    @Override
	    public void onFinish(ITestContext context) {

	        extent.flush();
	    }
	}


