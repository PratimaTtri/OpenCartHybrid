package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	@DataProvider(name="DataLogin")//name of data provider is must
	public String [][] getLoginData() throws IOException
	{   
		//Path of test data file
		String path=".\\testData\\OpenCart_TestData.xlsx";
		//Object of excel utility file to access the methods
		Excel_Utilities xlutil=new Excel_Utilities(path);
		int totalRowCount=xlutil.getRowCount("Sheet1");
		int totalCellCount=xlutil.getCellCount("Sheet1",1);
		
		//Define one array of same size=total row and total columns
		String [][] log_Data=new String[totalRowCount][totalCellCount];
		
	    //now read the data from xl file and store it in 2D array
		for(int i=1;i<=totalRowCount;i++)
		{
			for(int j=0;j<totalCellCount;j++)
			{
				log_Data[i-1][j]=xlutil.getCellData("Sheet1",i,j);
			}
		}
		return log_Data;//after reading and storing in array we are returning it here
	}

}
