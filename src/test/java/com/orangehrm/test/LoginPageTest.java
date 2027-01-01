package com.orangehrm.test;

import org.testng.Assert;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExtentManager;

public class LoginPageTest extends BaseClass{
	
	private LoginPage loginPage;
	private HomePage homePage;
	@BeforeMethod
	public void setupPage()
	{
		loginPage=new LoginPage(getDriver());
		homePage=new HomePage(getDriver());
		
	} 
	@Test(dataProvider="validLoginData", dataProviderClass=DataProviders.class)
	public void verifyValidLogin(String username, String password)
	{
		//ExtentManager.startTest("Valid Login test"); This has been implemented in test listeners
		System.out.println("Running test  Method 1 on thread: "+Thread.currentThread().getId());
		ExtentManager.logStep("Navigated to Login Page entering username and password");
		
		loginPage.login(username, password);
		ExtentManager.logStep("Verifying Admin tab is visible or not .");
		
		Assert.assertTrue(homePage.isAdminTabDisplayed(),"Admin tab should be visibable after successfull login");
		ExtentManager.logStep("Valididation successful" );
		
		homePage.logout();
		
		ExtentManager.logStep("Loggged out successfully!");
		staticWait(2);
		
	}
	
	@Test(dataProvider="inValidLoginData", dataProviderClass=DataProviders.class)
	public void invalidLogin(String username, String password )
	{
		//ExtentManager.startTest("Invalid Login test"); This has been implemented in test listeners
		System.out.println("Rinning testMethod 2 on thread: "+Thread.currentThread().getId());
		ExtentManager.logStep("Navigated to Login Page entering username and password");
		loginPage.login(username, password);
		String expectedErrorMessage="Invalid credentials12";
		
		Assert.assertTrue(loginPage.verifyErrorMessage(expectedErrorMessage),"Test Failed  Invalid error message");
		ExtentManager.logStep("Valididation successful" );
		
	}
	

}
