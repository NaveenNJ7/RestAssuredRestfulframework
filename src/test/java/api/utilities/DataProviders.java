package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
/*
	String path = System.getProperty("user.dir")+"//testdata//BookingId.xlsx";
	ExcelUtility xl = new ExcelUtility(path);
	we cant create this at class level, because in ExcelUtility class it may throw exception
	so create these inside method
	*/
	String path;
	ExcelUtility xl;
	
	
	@DataProvider(name="Data")
	public Object[][] getAllData() throws IOException
	{
		 path = System.getProperty("user.dir")+"//testdata//BookingId.xlsx";
		 xl = new ExcelUtility(path);
		int rows = xl.getRowCount("Sheet1");
		int cols = xl.getCellCount("Sheet1", 1); //row number may be 0 or 1
		
		Object[][] apidata = new Object[rows][cols];
		
		for(int r=1; r<=rows; r++)
		{
			for(int c=0; c<cols; c++)
			{
				apidata[r-1][c] = xl.getCellData("Sheet1", r, c);
			}
		}
		return apidata;
	} 
    
}
