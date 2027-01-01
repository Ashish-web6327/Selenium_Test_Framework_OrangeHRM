package com.orangehrm.test;

import org.testng.SkipException;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;

public class DummyClass extends BaseClass{
	@Test
	public void dummyTest()
	{
		//test checkin
		//ExtentManager.startTest("Start dummy test 1"); This has been implemented in test listeners
		String title= getDriver().getTitle();
		ExtentManager.logStep("Verifying the title");
		assert title.equals("OrangeHRM"):"Test Failed -Title is not matching";
		
		System.out.println("Test Passed=Title is Matching");
		//ExtentManager.logSkip("This case is skipped");

		//throw new SkipException("Skipping the test as part of testing");
		//to skip the test, uncomment below line
        //throw new SkipException("Skipping the test as part of Testing");

		
	}

}
