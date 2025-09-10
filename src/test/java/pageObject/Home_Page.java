package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Home_Page extends BasePage {
	
	//Constructor
	
	public Home_Page(WebDriver driver)
	{
		super(driver);
	}
   
	//Locator
	
	@FindBy(xpath="//a[normalize-space()='My Account']")
	WebElement myAccount;
	
    @FindBy(xpath="//a[normalize-space()='Register']")
    WebElement linkRegis;
    
    @FindBy(xpath="//a[normalize-space()='Login']")
    WebElement linkLogin;
    
    //Action method
    
    public void clickMyacount() 
    {
    	myAccount.click();
    	
    }
    
    public void clicklinkReg() 
    {
    	linkRegis.click();
    	
    }
    public void clickLogin()
    {
    	linkLogin.click();
    }
}
