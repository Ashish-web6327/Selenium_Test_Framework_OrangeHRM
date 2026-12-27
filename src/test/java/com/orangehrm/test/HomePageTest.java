package com.orangehrm.test;

import org.testng.Assert;

import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExtentManager;

public class HomePageTest extends BaseClass{
	
	private LoginPage loginPage;
	private HomePage homePage;
	
	@BeforeMethod
	public void setupPages()
	{
		loginPage= new LoginPage(getDriver());
		homePage=new HomePage(getDriver());
		
		
	}
	@Test(dataProvider="validLoginData", dataProviderClass=DataProviders.class)
	public void verifyOrangeHRMLogo(String username, String password)
	{
		//ExtentManager.startTest("Home Page logo test"); This has been implemented in test listeners
		ExtentManager.logStep("Navigate to login Page entering username and password ");
		loginPage.login(username, password);
		ExtentManager.logStep("Verifying logo is visiable or not");
		Assert.assertTrue(homePage.isOrangeHRMLogoDisplayed(),"Logo is not visiable ");
		ExtentManager.logStep("Validation Successfully!");
		homePage.logout();
		ExtentManager.logStep("Logged out Successfully!");
		
	}

}
