package testpackage;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import basepackage.BaseClass;
import pagepackage.HomePage;
import utilpckg.VarmukilSheets;

public class SearchTestDatadriven extends BaseClass{
	@DataProvider(name="searchData")
	public Object[][] searchData() throws IOException{
		String path="C:\\Users\\aarat\\Downloads\\Untitled spreadsheet (4).xlsx";
		return VarmukilSheets.getTestData(path,"Sheet1");
	}
	@Test(dataProvider="searchData")
	public void searchTestDatadriven(String products)
	{
		HomePage hp=new HomePage(driver);
		hp.searchMthd();
		hp.setValues(products);
		hp.product();;

		System.out.println("Searched Products: "+products);
		
	}
}
	