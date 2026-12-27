package com.orangehrm.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	//private static Map<Long, WebDriver> driverMap = new HashMap<>();
	private static final Map<Long, WebDriver> driverMap = new ConcurrentHashMap<>();

	// Initialize the Extent Report

	public synchronized static ExtentReports getReporter() {
		if (extent == null) {
			String reportPath = System.getProperty("user.dir") + "/src/test/resources/ExtentReport/ExtentReport.html";
			ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
			spark.config().setReportName("Automation Test Report");
			spark.config().setDocumentTitle("OrangeHRM Report");
			spark.config().setTheme(Theme.DARK);

			extent = new ExtentReports();
			extent.attachReporter(spark);

			// Adding System Information

			extent.setSystemInfo("Operting System", System.getProperty("os.name"));
			extent.setSystemInfo("Java Version", System.getProperty("java.version"));
			extent.setSystemInfo("User name", System.getProperty("user.name"));

		}
		return extent;

	}

	// Start the test
	public synchronized static ExtentTest startTest(String testName) {
		ExtentTest extentTest = getReporter().createTest(testName);
		test.set(extentTest);
		return extentTest;

	}

	// End the test
	/*
	public synchronized static void endTest() {
		getReporter().flush();
	}
	*/

	// Get Current Thread's test

	public synchronized static ExtentTest getTest() {
		return test.get();

	}
	
	public synchronized static void endTest() {
	    if (extent != null) {
	        extent.flush();
	    }
	    test.remove();
	}

	// Method to get the name of current test

	public static String getTestName() {
		ExtentTest currentTest = getTest();
		if (currentTest != null) {
			return currentTest.getModel().getName();
		} else {
			return "No test is currently active for this thread";

		}

	}
	// Log a step

	public static void logStep(String logMessage) {
		getTest().info(logMessage);
	}

	// Log a step validation with screenshot
	public static void logStepWithScreenshot(WebDriver driver, String logMessage, String screenShotMessage) {
		getTest().pass(logMessage);
		// Screenshot Method
		attachScreenshot(driver, screenShotMessage);

	}

	// log a failure

	public static void logFailure(WebDriver driver, String logMessage, String screenShotMessage) {
		String colorMessage=String.format("<span style='color:red;'>%s</span>", logMessage);
		
		getTest().fail(colorMessage);
		// method for screenshot
		attachScreenshot(driver, screenShotMessage);

	}
	// log a failure for API

		public static void logFailureAPI(String logMessage) {
			String colorMessage=String.format("<span style='color:red;'>%s</span>", logMessage);
			
			getTest().fail(colorMessage);
			// method for screenshot
		
		}
		
		// Log a step validation for API
		public static void logStepValidationForAPI( String logMessage) {
			getTest().pass(logMessage);
			// Screenshot Method

		}

	// log Skip
	public static void logSkip(String logMessage) {
		String colorMessage=String.format("<span style='color:orange;'>%s</span>", logMessage);
		getTest().skip(colorMessage);
	}

	// Take a screenshot with date and time in the file
	public synchronized static String takeScreenshot(WebDriver driver, String screenshotName) {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);

		String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH_mm_ss").format(new Date());

		// Saving the Screenshot to file

		String destPath = System.getProperty("user.dir") + "/src/test/resources/screenshots/" + screenshotName + "_"
				+ timeStamp + ".png";

		File finalPath = new File(destPath);
		try {
			FileUtils.copyFile(src, finalPath);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// Convert Screenshot to Base64 for embading in the Report

		String base64Format = convertToBase64(src);
		return base64Format;

	}

	// Covert screenshot to Base64 format
	public static String convertToBase64(File screenShotFile) {
		String base64Format = "";

		byte[] fileContent;
		try {
			fileContent = FileUtils.readFileToByteArray(screenShotFile);
			base64Format = Base64.getEncoder().encodeToString(fileContent);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Covert the byte array to Base64 String
		return base64Format;

	}

	// Attach screenshot to report using Base64
	public synchronized static void attachScreenshot(WebDriver driver, String message) {
		try {
			String screenshotBase64 = takeScreenshot(driver, getTestName());
			getTest().info(message, com.aventstack.extentreports.MediaEntityBuilder
					.createScreenCaptureFromBase64String(screenshotBase64).build());
		} catch (Exception e) {
			getTest().fail("Failed to attach the screenshot" + message);

		}

	}

	// Register WebDriver for current Thread
	public static void registerDriver(WebDriver driver) {
		driverMap.put(Thread.currentThread().getId(), driver);

	}

}
