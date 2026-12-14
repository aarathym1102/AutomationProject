package testpackage;

import java.io.IOException;

import org.testng.annotations.Test;

import basepackage.BaseClass;
import pagepackage.CartPage;
import pagepackage.HomePage;
import pagepackage.ProductPage;

public class CartTest  extends BaseClass{
	@Test
	public void cartTestMthd() throws IOException
	{
		HomePage hp=new HomePage(driver);
		hp.searchMthd();
		hp.setValues("Reversible pearl and Multi");
	    hp.product();
	
		ProductPage pp=new ProductPage(driver);
	       pp.addCartMthd();
	       pp.goCartMthd();
		
		CartPage cp=new CartPage(driver);
		
		cp.increaseMthd();
		cp.decreaseMthd();
		cp.takeCartScreenshot();
		cp.checkoutMthd();
		
		
		
	}

}
