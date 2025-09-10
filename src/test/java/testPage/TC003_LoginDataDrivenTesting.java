package testPage;

import org.testng.Assert;
import org.testng.annotations.Test;

import base_TestUtility.TestBase;
import pageObject.Home_Page;
import pageObject.LoginPage;
import pageObject.MyAccoutPage;
import utilities.DataProviders;



public class TC003_LoginDataDrivenTesting extends TestBase {
	@Test(dataProvider="DataLogin",dataProviderClass=DataProviders.class,groups="datadriven")
	//Name of data provider is mandatory
	//also data provider is indifferent packegae so we need to add on emore parameters of data provider
	public void verify_LoginDDT(String el,String pdw,String exp)
	{
		log.info("******TC003LoginDataDrivenTesting starting*****");
		
		//Homepage
		Home_Page hp=new Home_Page(driver);
		hp.clickMyacount();
		hp.clickLogin();
		
		//LoginPage
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(el);//reading from properties file
		lp.set_Password(pdw);
		lp.clickLogin();
		
		//Myaccount page
		MyAccoutPage mac=new MyAccoutPage(driver);
		boolean target_Page=mac.myAccountExists();
		Assert.assertEquals(target_Page, true);
		
		//Now verify the test case
		//1)Valid Data-Login Success-Test Passed-Logout
		    //else Valid data-login failed-Test Failed
		
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(target_Page==true)
			{
				mac.clickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		//If Invalid data-LoginSuccess-Test failed-Logout
		//else Invalid data-loginfail-Test Pass
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(target_Page==true)
			{
				mac.clickLogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		
	}
		
	}

