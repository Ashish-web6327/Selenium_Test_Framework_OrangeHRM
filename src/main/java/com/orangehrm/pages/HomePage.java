package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class HomePage {

	private ActionDriver actionDriver;
	
	//Initilize the locators 
	
	private By adminTabLink=By.xpath("//span[text()='Admin']");
	private By userIdBtn=By.className("oxd-userdropdown-name");
	private By logoutBtn=By.xpath("//a[text()='Logout']");
	private By orangeHrmLogo=By.xpath("//div[@class='oxd-brand-banner']//img");
	private By pimTab = By.xpath("//span[text()='PIM']");
	private By employeeSearch = By.xpath("//label[text()='Employee Name']/parent::div/following-sibling::div/div/div/input");
	private By searchButton = By.xpath("//button[@type='submit']");
	private By emplFirstAndMiddleName = By.xpath("//div[@class='oxd-table-card']/div/div[3]");
	private By emplLastName = By.xpath("//div[@class='oxd-table-card']/div/div[4]");
	
	/*
	//constructer
	public HomePage(WebDriver driver) {
		this.actionDriver=new ActionDriver(driver);
		
	}*/
	public HomePage(WebDriver driver)
	{
		this.actionDriver=BaseClass.getActionDriver();
	}
	
	//Method to verify the Admin tab displayed
	
	public boolean isAdminTabDisplayed()
	{
		return actionDriver.isDisplayed(adminTabLink);
		
		
	}
	
	//Method to verify the orangeHRM logo
	public boolean isOrangeHRMLogoDisplayed()
	{
		return actionDriver.isDisplayed(orangeHrmLogo);
		
	}
	
	//method to logot from application
	public void logout()
	{
		actionDriver.click(userIdBtn);
		actionDriver.click(logoutBtn);
	}
	
	//Metyhod to Navigate to PIM tab
	public void clickOnPIMTab()
	{
		actionDriver.click(pimTab);
	}
	//Method to serch emp
	public void employeeSearch(String value)
	{
		actionDriver.enterText(employeeSearch, value);
		actionDriver.click(searchButton);
		actionDriver.scrollToElement(emplFirstAndMiddleName);
	}
	
	//Verify employee first and middle name
		public boolean verifyEmployeeFirstAndMiddleName(String emplFirstAndMiddleNameFromDB) {
			return  actionDriver.compareText(emplFirstAndMiddleName, emplFirstAndMiddleNameFromDB);
		}
		
		//Verify employee first and middle name
		public boolean verifyEmployeeLastName(String emplLastFromDB) {
			return  actionDriver.compareText(emplLastName, emplLastFromDB);
		}
}
