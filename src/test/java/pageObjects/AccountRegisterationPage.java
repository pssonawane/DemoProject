package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegisterationPage extends BasePage{

	//Constructor
	public AccountRegisterationPage(WebDriver driver) {
		super(driver);
	}
	
	
	//Locator
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txt_FirstName;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txt_LastName;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txt_email;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txt_password;
	
	@FindBy(xpath="//button[normalize-space()='Continue']")
	WebElement btn_continue;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement btn_agree;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement txt_confirmationMessage;
	
	
	//Action Methods
	public void setFirstName(String firstName) {
		txt_FirstName.sendKeys(firstName);
	}
	
	public void setLastName(String lastName) {
		txt_LastName.sendKeys(lastName);
	}
	
	public void setEmail(String emailID) {
		txt_email.sendKeys(emailID);
	}
	
	public void setPassword(String password) {
		txt_password.sendKeys(password);
	}
	
	
	public void clickAgree() {
		btn_agree.click();
	}
	
	public void clickContinue() {
		btn_continue.click();
	}
	
	public String getConfirmationMessage() {
		return txt_confirmationMessage.getText();
	}
	
	
}
