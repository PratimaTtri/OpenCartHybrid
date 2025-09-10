package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage	{
	//Constructor
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locator
	@FindBy(xpath="//input[@id='input-email']")
	WebElement emailAddress;
	@FindBy(xpath="//input[@id='input-password']")
	WebElement password;
	@FindBy(xpath="//input[@value='Login']")
	WebElement btnLogin;
	
	//Action Method
	
	public void setEmail(String elm)
	{
		emailAddress.sendKeys(elm);
	}
    
	public void set_Password(String passw)
	{
		password.sendKeys(passw);
	}
	public void clickLogin()
	{
		btnLogin.click();
	}
}
