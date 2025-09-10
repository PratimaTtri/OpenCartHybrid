package base_TestUtility;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger; 


public class TestBase {
	public static WebDriver driver;
	public Logger log;
	public Properties p;
	@BeforeClass(groups= {"sanity","regression","master","datadriven"})
	@Parameters({"os","browser"})
	public void setUp(String oss, String br) throws IOException
	{   
		log=LogManager.getLogger(this.getClass());
		switch(br)
		{
		case "chrome": driver=new ChromeDriver();
		break;
		case "firefox": driver=new FirefoxDriver();
		break;
		default:System.out.println("Invalid browser name");
		return;
        }
		FileInputStream file=new FileInputStream(".//src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		//driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		driver.get(p.getProperty("appUrl"));//reading url from properties file
		//driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		
	}
	@AfterClass(groups= {"sanity","regression","master"})
	public void tearDown()
	{
		//driver.close();
	}
	
	public String captureScreenShot(String tname)
	{
		String timStamp=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		TakesScreenshot ts=(TakesScreenshot)driver;
		File sourceFile=ts.getScreenshotAs(OutputType.FILE);
		String targetFilePath=System.getProperty("user.dir")+"\\ScreenShot\\"+tname+"_"+timStamp+".png"; 
	    File targetFile=new File(targetFilePath);
	    sourceFile.renameTo(targetFile);
	    return targetFilePath;
	
	}
	
	 //For passing random string alphabets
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
}
