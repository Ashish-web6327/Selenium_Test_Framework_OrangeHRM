package com.orangehrm.listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;

public class TestListener implements ITestListener, IAnnotationTransformer {

	@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
		annotation.setRetryAnalyzer(RetryAnalyzer.class);
	}

	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExtentManager.startTest(testName);
		ExtentManager.logStep("Test Started: " + testName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = result.getMethod().getMethodName();

		if (!result.getTestClass().getName().toLowerCase().contains("api")) {
			WebDriver driver = BaseClass.getDriverOrNull();
			if (driver != null) {
				ExtentManager.logStepWithScreenshot(driver, "Test Passed Successfully!",
						"Test End: " + testName + " - ✔ Test Passed");
			} else {
				ExtentManager.logStep("Test End: " + testName + " - ✔ Test Passed (WebDriver already closed)");
			}
		} else {
			ExtentManager.logStepValidationForAPI("Test End: " + testName + " - ✔ Test Passed");
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		String failureMessage = (result.getThrowable() != null)
				? result.getThrowable().getMessage()
				: "Unknown failure (no exception message)";
		ExtentManager.logStep(failureMessage);

		if (!result.getTestClass().getName().toLowerCase().contains("api")) {
			WebDriver driver = BaseClass.getDriverOrNull();
			if (driver != null) {
				ExtentManager.logFailure(driver, "Test Failed!", "Test End: " + testName + " - ❌ Test Failed");
			} else {
				ExtentManager.logStep("Test End: " + testName + " - ❌ Test Failed (WebDriver already closed)");
			}
		} else {
			ExtentManager.logFailureAPI("Test End: " + testName + " - ❌ Test Failed");
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExtentManager.logSkip("Test Skipped " + testName);
	}

	@Override
	public void onStart(ITestContext context) {
		ExtentManager.getReporter();
	}

	@Override
	public void onFinish(ITestContext context) {
		ExtentManager.endTest();
	}
}