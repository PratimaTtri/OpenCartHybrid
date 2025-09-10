package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import base_TestUtility.TestBase;

public class ExtentReportManager implements ITestListener {
	public ExtentSparkReporter sparkReporter;//Look and feel of report
	public ExtentReports extent;//populates some common info like os,tester name 
	public ExtentTest test;//Creating test case entries like pass fail or skipped
	String repName;
	
	public void onStart(ITestContext testContext)
	{
		/*SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		Date dt=new Date();
		String currentdatetimestamp=df.format(dt);*/
		
		String timeStamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());//time stamp
		repName="Test-Report-" +timeStamp+".html";//generate report name and format
		sparkReporter=new ExtentSparkReporter("/OpenCart_Hybrid_101/reports"+repName);//Specify location of the report
	
		sparkReporter.config().setDocumentTitle("OpneCart-Automation_Report");//Title of report
		sparkReporter.config().setReportName("OpneCart-Functional_Testing");//Name of the report
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Application", "openCart");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub-Module", "Customers");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		extent.setSystemInfo("Envoirnment", "QA");
		
		String os=testContext.getCurrentXmlTest().getParameter("os");//operating system name
		extent.setSystemInfo("Operating-System", os);
	
		String browser=testContext.getCurrentXmlTest().getParameter("browser");//Browser name
		extent.setSystemInfo("Operating-System", browser);
		
		List<String> includeGroups=testContext.getCurrentXmlTest().getIncludedGroups();//all the groups name
		if(!includeGroups.isEmpty())
		{
			extent.setSystemInfo("Groups", includeGroups.toString());
		}
	
	}
   
	public void onTestSuccess(ITestResult result)
	{
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());//To disply the groups in report
		test.log(Status.PASS, result.getName()+"gotSuccesfully executed");
	}
	
	public void onTestFailure(ITestResult result)
	{
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL, result.getName()+"got Failed");
		test.log(Status.INFO, result.getThrowable().getMessage());
		
		try {
			String imgPath=new TestBase().captureScreenShot(result.getName());
			test.addScreenCaptureFromPath(imgPath);
			}
		catch(Exception ei)
		{
			ei.printStackTrace();
		}
		
	}
	public void onTestSkip(ITestResult result)
	{
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName()+"got Skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());
	}
	public void onTestFinish(ITestContext testContext)
	{
		extent.flush();
		
		String pathOfExtentReport=System.getProperty("user.dir")+"\\reports"+repName;
		File extentReport=new File(pathOfExtentReport);
		try {
			Desktop.getDesktop().browse(extentReport.toURI());
		}catch(IOException ei)
		{
			ei.printStackTrace();
		}
	}
}
