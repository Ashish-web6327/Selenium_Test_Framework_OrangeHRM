package com.orangehrm.test;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DBConnection;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExtentManager;

public class DBVerificationTest extends BaseClass {
	
	private LoginPage loginPage;
	private HomePage homePage;
	
	@BeforeMethod
	public void setupPages() {
		loginPage= new LoginPage(getDriver());
		homePage= new HomePage(getDriver());
		
	}
	

	@Test(dataProvider="emplVerification", dataProviderClass=DataProviders.class)
	public void verifyEmployeeNameFromDB(String emplID, String emplName ) {
		
		SoftAssert softAssert= new SoftAssert();
		
		ExtentManager.logStep("Login with Admin Credentials");
		loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
		
		ExtentManager.logStep("click on PIM tab");
		
		homePage.clickOnPIMTab();
		ExtentManager.logStep("Search for Employee");
		
		homePage.employeeSearch(emplName);
		
		String employee_id=emplID;
		
		//Fetch the data into a map
		
		Map<String, String> employeeDetails= DBConnection.getEmployeeDetails(employee_id);
		
		String emplFirstName= employeeDetails.get("firstName");
		String emplMiddleName= employeeDetails.get("middleName");
		String emplLastName= employeeDetails.get("lastName");
		
		String emplFirstAndMiddleName=(emplFirstName+" "+emplMiddleName).trim();
		
		//Validation for first name and middle name
		ExtentManager.logStep("Verify the employee first and middle name");
		
		softAssert.assertTrue(homePage.verifyEmployeeFirstAndMiddleName(emplFirstAndMiddleName),"First and Middle name is not matching");
		
		//Va.idation for last name 
		ExtentManager.logStep("Verify the employee Last name");
		
		softAssert.assertTrue(homePage.verifyEmployeeLastName(emplLastName),"Last name is nor matching");
		
		ExtentManager.logStep("Db Validation completed");
		
		softAssert.assertAll();
		
		
	}
}
