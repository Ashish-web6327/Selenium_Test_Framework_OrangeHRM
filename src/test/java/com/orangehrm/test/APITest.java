package com.orangehrm.test;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.utilities.APIUtility;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;

import io.restassured.response.Response;

public class APITest {

	@Test
	public void verifyGetUserAPI() {

		SoftAssert softAssert = new SoftAssert();

		// Step1: Define API end point

		String endPoint = "https://jsonplaceholder.typicode.com/users/1";

		ExtentManager.logStep("API endPoint" + endPoint);

		// Step2: Send Get request

		ExtentManager.logStep("Sending GET request to API");
		Response response = APIUtility.sendGetRequest(endPoint);

		// Step3: Validate the status code

		ExtentManager.logStep("Validating API response Status code");
		boolean isStatusCodeValid = APIUtility.validateStatusCode(response, 200);

		softAssert.assertTrue(isStatusCodeValid, "Status code is not as expected");

		if (isStatusCodeValid) {
			ExtentManager.logStepValidationForAPI("Status code Validation Passed");

		} else {
			ExtentManager.logFailureAPI("Status code Validation failed");

		}

		// Step 4: Validate username

		ExtentManager.logStep("Validate respose body for username");

		String userName = APIUtility.getJsonValue(response, "username");

		boolean isUserNameValid = "Bret".equals(userName);

		softAssert.assertTrue(isUserNameValid, "Usernameis not Valid");

		if (isUserNameValid) {
			ExtentManager.logStepValidationForAPI("Username Validation Passed!");

		} else {
			ExtentManager.logFailureAPI("Status code Validation failed");

		}

		// Step 5: Validate email address

		ExtentManager.logStep("Validate respose body for email");

		String userEmail = APIUtility.getJsonValue(response, "email");

		boolean isUserEmailValid = "Sincere@april.biz".equals(userEmail);

		softAssert.assertTrue(isUserEmailValid, "Email is  not Valid");

		if (isUserEmailValid) {
			ExtentManager.logStepValidationForAPI("Email Validation Passed!");

		} else {
			ExtentManager.logFailureAPI("Status code Validation failed");

		}
		softAssert.assertAll();
	}

}
