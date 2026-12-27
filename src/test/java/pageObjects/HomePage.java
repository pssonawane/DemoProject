package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	
	public HomePage(WebDriver driver) {
		
		super(driver);
	}
	
	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement txt_MyAccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement txt_register;
	
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement txt_login;
	
	
	public void clickMyAccountOptions() {
		txt_MyAccount.click();
	}

	public void clickRegister() {
		txt_register.click();
	}
	
	public void clickLogin() {
		txt_login.click();
	}
}
