package testpackage;

import org.testng.annotations.Test;

import basepackage.BaseClass;
import pagepackage.HomePage;

public class HomeTest  extends BaseClass{
	@Test 
	public void searchPrdctTst()
	{
		HomePage hp=new HomePage(driver);
		hp.searchMthd();
		hp.setValues("Reversible pearl and Multi");
		hp.product();;
		
	}

}
