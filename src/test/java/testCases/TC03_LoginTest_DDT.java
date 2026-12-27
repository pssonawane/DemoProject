package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.TestBase;
import utilities.DataProviders;

public class TC03_LoginTest_DDT extends TestBase{
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="DataDriven")
	public void verify_login(String email, String pwd, String exp) {
		
		try {
		HomePage home=new HomePage(driver);
		
		home.clickMyAccountOptions();
		home.clickLogin();
		
		LoginPage login=new LoginPage(driver);
		
		login.setEmailId(email);
		login.setPassword(pwd);
		login.clickLogin();
		
		MyAccountPage acc=new MyAccountPage(driver);
		boolean myaccount = acc.isMyAccountPageExist();
		
		if(exp.equalsIgnoreCase("Valid")) 
		{
			if(myaccount==true) {
				acc.clickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		if(exp.equalsIgnoreCase("Invalid")) {
			if(myaccount==true) {
				acc.clickLogout();
				Assert.assertTrue(false);
			}
			else {
				Assert.assertTrue(true);
			}
		}
		}
		catch(Exception e){
			Assert.fail();
		}
		
	
	}

}
