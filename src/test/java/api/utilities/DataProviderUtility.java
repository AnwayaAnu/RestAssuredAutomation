package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderUtility 
{
	//DataProvider 1
	
		@DataProvider(name="UserData")
		public String [][] getData() throws IOException
		{
			String path="/Users/anwaya/eclipse-workspace1/PetStore/testData/practiceapi.xlsx";//taking xl file from testData
			
			ExcelUtility xlutil=new ExcelUtility(path);//creating an object for XLUtility
			
			int totalrows=xlutil.getRowCount("Sheet2");	
			int totalcols=xlutil.getCellCount("Sheet2",1);
					
			String logindata[][]=new String[totalrows][totalcols];//created for two dimension array which can store the data user and password
			
			for(int i=1;i<=totalrows;i++)  //1   //read the data from xl storing in two deminsional array
			{		
				for(int j=0;j<totalcols;j++)  //0    i is rows j is col
				{
					logindata[i-1][j]= xlutil.getCellData("Sheet2",i, j);  //1,0
				}
			}
		return logindata;//returning two dimension array
					
		}
		
		@DataProvider(name = "userName")
		public String[] userName() throws IOException
		{
			String path="/Users/anwaya/eclipse-workspace1/PetStore/testData/practiceapi.xlsx";//taking xl file from testData
			
			ExcelUtility xlutil=new ExcelUtility(path);//creating an object for XLUtility
			
			int totalrows=xlutil.getRowCount("Sheet2");	
			
			String uname[] = new String[totalrows];
			
			for(int i=1;i<=totalrows;i++)
			{
				uname[i-1] = xlutil.getCellData("Sheet2", i, 1);
			}
			
			return uname;
		}
}
