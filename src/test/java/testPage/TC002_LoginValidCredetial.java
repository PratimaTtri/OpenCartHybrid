package testPage;

import org.testng.Assert;
import org.testng.annotations.Test;

import base_TestUtility.TestBase;
import pageObject.Home_Page;
import pageObject.LoginPage;
import pageObject.MyAccoutPage;

public class TC002_LoginValidCredetial extends TestBase{
	
	@Test(groups={"sanity","master"})
	
	public void verify_Login()
	{
		log.info("******TC002LoginValidCredetial starting*****");
		try {
		//Homepage
		Home_Page hp=new Home_Page(driver);
		hp.clickMyacount();
		hp.clickLogin();
		
		//LoginPage
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));//reading from properties file
		lp.set_Password(p.getProperty("password"));
		lp.clickLogin();
		
		//Myaccount page
		MyAccoutPage mac=new MyAccoutPage(driver);
		boolean target_Page=mac.myAccountExists();
		Assert.assertEquals(target_Page, true);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
	}

}
