package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegisterationPage;
import pageObjects.HomePage;
import testBase.TestBase;

public class TC01_AccountRegistrationTest extends TestBase{

	@Test(groups= {"Regression", "Master"})
	public void verify_account_registration() {
		
		HomePage home = new HomePage(driver);
		
		home.clickMyAccountOptions();
		home.clickRegister();
		
		AccountRegisterationPage obj = new AccountRegisterationPage(driver);
		
		obj.setFirstName(randomString().toUpperCase(null));
		obj.setLastName(randomString().toUpperCase(null));
		obj.setEmail(randomString()+"@gmail.com");
		obj.setPassword(randomAlphaNumberic());
		obj.clickAgree();
		obj.clickContinue();
		
		String confirmmsg= obj.getConfirmationMessage();
		
		Assert.assertEquals(confirmmsg, "Your Account Has Been Created!");
	}
}
