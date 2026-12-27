package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.TestBase;

public class TC02_LoginTest extends TestBase{
	
	@Test(groups={"Sanity", "Master"})
	public void verify_login() {
		
		
		try {
		HomePage home=new HomePage(driver);
		
		home.clickMyAccountOptions();
		home.clickLogin();
		
		LoginPage login=new LoginPage(driver);
		
		login.setEmailId(p.getProperty("emailId"));
		login.setPassword(p.getProperty("password"));
		login.clickLogin();
		
		MyAccountPage acc=new MyAccountPage(driver);
		boolean myaccount = acc.isMyAccountPageExist();
		
		acc.clickLogout();
		Assert.assertTrue(myaccount, "Login is Failed");
		}
		catch(Exception e){
			Assert.fail();
		}
	}

}
