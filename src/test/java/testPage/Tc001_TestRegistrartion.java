package testPage;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base_TestUtility.TestBase;
import pageObject.Home_Page;
import pageObject.RegistrationPage;

public class Tc001_TestRegistrartion extends TestBase {
	
	/*WebDriver driver;
	@BeforeClass
	public void setUp()
	{  
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		
	}
	@AfterClass
	public void tearDown()
	{
		//driver.close();
	}
    */
	
	
	@Test(groups={"regression","master"})
	
	public void registration_Test() 
	{  
		try {
		log.info("*******Starting Tc001_TestRegistrartion*********");
		//First we need to got to home page
		Home_Page hp=new Home_Page(driver);
		//Thread.sleep(3000);
		
		hp.clickMyacount();
		log.info("******Clicked on myAccount link******");
		hp.clicklinkReg();
		//Thread.sleep(3000);
		log.info("******Clicked on Registrattion link******");
		//Now go to registration page
		RegistrationPage rpg=new RegistrationPage(driver);
		
		log.info("******Filling registrion form******");
		rpg.setupFname(randomString().toUpperCase());
		rpg.setUpLname(randomString().toUpperCase());
		rpg.setUpEmail(randomString()+"@gmail.com");
		rpg.setupTele(randomNum());
		
		String nl=randomLettrNum();
		rpg.setUpPasswd(nl);
		rpg.setUpCfpwd(nl);
		rpg.clickSub();
		rpg.clickPrivacy();
		rpg.clickContinu();
		log.info("*******Validating expected message****");
		String msg=rpg.getConfMasg();
		Assert.assertEquals(msg, "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			log.error("Test Failed****");
			log.debug("*****Test Debug info****");
			Assert.fail();
		}
	}
	/*
	 * //For passing random string alphabets
	public String randomString()
	{
		String randomSt=RandomStringUtils.randomAlphabetic(4);
		return randomSt;
	}
	 //For passing random num-Telephone
	public String randomNum()
	{
		String randomN=RandomStringUtils.randomNumeric(10);
		return randomN;
	}
	
	//For alphanumeric value-Password
    public String randomLettrNum()
    {
    	String lnum=RandomStringUtils.randomAlphanumeric(8);
    	return lnum;
    	
    }
	*/
}
