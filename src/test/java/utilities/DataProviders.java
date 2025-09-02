package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	//DataProvider 1
	
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException
	{
		String path=".\\testData\\Opencart_LoginData.xlsx"; 	//taking xl file from TestData
		
		ExcelUtility xlutil= new ExcelUtility(path);	//creating an object for XLUtility
		
		int totalrows=xlutil.getRowCount("Sheet1");
		int totalcols=xlutil.getCellCount("Sheet1", 1);
		
		String logindata[][]= new String[totalrows][totalcols]; //Created for 2 dimensional array
		
		for(int i=1; i<=totalrows;i++)	// Read the data from xl storing in 2 dimensional array
		{
			for(int j=0;j<totalcols;j++)	// i=row, j=cols
			{
				logindata[i-1][j]= xlutil.getCellData("Sheet1", i, j);
			}
		}
		return logindata;	//returning 2 dimensional array
	}

}
