package listener;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ISuiteResult;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Configuration.BaseClass;

public class ListenerImplementation implements ITestListener, ISuiteListener {
	public ExtentSparkReporter spark;
	public ExtentReports report;
	public ExtentTest test;

	// Additional Code for make report more attractive
	private int passCount = 0;
	private int failCount = 0;
	private int skipCount = 0;

	@Override
	public void onStart(ISuite suite) {
		Reporter.log("Report configuration", true);
		Date d = new Date();
		String newdate = d.toString().replace(" ", "_").replace(":", "_");
		spark = new ExtentSparkReporter("./AdvanceReport/report_" + newdate + ".html");
		spark.config().setDocumentTitle("Ninza CRM Test Report");
		spark.config().setReportName("CRM report");
		spark.config().setTheme(Theme.DARK);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Window11");
		report.setSystemInfo("Browser", "edge");
		// Additional
		report.setSystemInfo("Java Version", System.getProperty("java.version"));
		report.setSystemInfo("User", System.getProperty("user.name"));
		report.setSystemInfo("Environment", "QA");
	}

	@Override
	public void onFinish(ISuite suite) {
		// Additional Code to get the percentage of pass failed and skiped TC
		int total = 0, passed = 0, failed = 0, skipped = 0;

	    for (ISuiteResult r : suite.getResults().values()) {
	        ITestContext context = r.getTestContext();
	        total += context.getAllTestMethods().length;
	        passed += context.getPassedTests().size();
	        failed += context.getFailedTests().size();
	        skipped += context.getSkippedTests().size();
	    }

	    String passPercent = total > 0 ? String.format("%.2f", (passed * 100.0 / total)) + "%" : "0%";
	    String failPercent = total > 0 ? String.format("%.2f", (failed * 100.0 / total)) + "%" : "0%";
	    String skipPercent = total > 0 ? String.format("%.2f", (skipped * 100.0 / total)) + "%" : "0%";

	    report.setSystemInfo("Total Tests", String.valueOf(total));
	    report.setSystemInfo("Passed", passed + " (" + passPercent + ")");
	    report.setSystemInfo("Failed", failed + " (" + failPercent + ")");
	    report.setSystemInfo("Skipped", skipped + " (" + skipPercent + ")");
	    //*********************************

		// Mam Code
		report.flush();
		Reporter.log("Report backup", true);
	}

	@Override
	public void onTestStart(ITestResult result) {
		test = report.createTest(result.getMethod().getMethodName());
		
		 // Additional Code - to Attach groups (categories) to extent report
	    if (result.getMethod().getGroups().length > 0) {
	        test.assignCategory(result.getMethod().getGroups());
	    }
	    //**************************
	    
		test.log(Status.INFO, "🚀 Test Started:" + result.getMethod().getMethodName() + "Execution Started====");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "✅ Test Passed: " + result.getMethod().getMethodName() + " Success ====");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		test.log(Status.FAIL, "❌ Test Failed: " + testname);
        test.log(Status.FAIL, result.getThrowable());
		
		Date d = new Date();
		String newdate = d.toString().replace(" ", "_").replace(":", "_");

		// Downcase webdriver to Takescreenshots interface
		TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver;
		String src = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(src, testname + newdate);

		test.log(Status.FAIL, " ========= " + testname + "======== FAILURE =======");

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, "⚠️ Test Skipped:" + result.getMethod().getMethodName() + "======= SKIPPED=====");
	}

}
