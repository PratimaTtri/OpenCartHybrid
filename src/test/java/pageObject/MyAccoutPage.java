package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccoutPage extends BasePage {
	
	//Constructor
    public MyAccoutPage(WebDriver driver) 
    {
    	super(driver);
    }
    
    //Locator
    @FindBy(xpath="//h2[normalize-space()='My Account']")
    WebElement myAcout;
    @FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
    WebElement linkLogout;
    
    //Action method
    
    public boolean myAccountExists()
    {   try {
    	return (myAcout.isDisplayed());
    }
    catch(Exception e)
    {
    	return false;
    }
	
    }
    
    public void clickLogout()
    {
    	linkLogout.click();
    }
}
