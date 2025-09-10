package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {
   
	//Constructor
	 public RegistrationPage(WebDriver driver)
	 {
		 super(driver);
	 }
	 
	 //Locators
	 
	 @FindBy(xpath="//input[@id='input-firstname']")
	 WebElement fnam;
	 @FindBy(xpath="//input[@id='input-lastname']")
	 WebElement lnam;
	 @FindBy(xpath="//input[@id='input-email']")
	 WebElement eml;
	 @FindBy(xpath="//input[@id='input-telephone']")
	 WebElement tel;
	 @FindBy(xpath="//input[@id='input-password']")
	 WebElement pawd;
	 @FindBy(xpath="(//input[@id='input-confirm'])[1]")
	 WebElement cpwd;
	 @FindBy(xpath="//label[normalize-space()='Yes']")
	 WebElement sub;
	 @FindBy(xpath="//input[@name='agree']")
	 WebElement privac;
	 @FindBy(xpath="//input[@value='Continue']")
	 WebElement contiButton;
	 @FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	 WebElement confMsg;
	 //Actions Method
	 public void setupFname(String fn)
	 {
		 fnam.sendKeys(fn);
	 }
	 public void setUpLname(String ln)
	 {
		 lnam.sendKeys(ln); 
	 }
	 public void setUpEmail(String en)
	 {
		 eml.sendKeys(en);
	 }
	 public void setupTele(String phn)
	 {
		 tel.sendKeys(phn);
	 }
	 public void setUpPasswd(String pd)
	 {
		 pawd.sendKeys(pd);
	 }
	 public void setUpCfpwd(String cpd)
	 {
		 cpwd.sendKeys(cpd);
	 }
	 public void clickSub()
	 {
		 sub.click(); 
	 }
	 public void clickPrivacy()
	 {
		 privac.click();
	 }
	 public void clickContinu()
	 {
		 contiButton.click();
	 }
	 public String getConfMasg()
	 {  try {
		 String cMsg=confMsg.getText();
		 return cMsg;
	 }
	 catch( Exception e)
	 {
		 String emsg=e.getMessage();
		 return emsg;
	 }
	 }
}
