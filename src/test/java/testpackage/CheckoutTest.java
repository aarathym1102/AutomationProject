package testpackage;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import basepackage.BaseClass;
import extentreport.Reports;
import pagepackage.CartPage;
import pagepackage.CheckoutPage;
import pagepackage.HomePage;
import pagepackage.ProductPage;
@Listeners(Reports.class)

public class CheckoutTest extends BaseClass{
	@Test
	public void checkoutMthd()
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
		cp.checkoutMthd();

		CheckoutPage ch=new CheckoutPage(driver);
	    ch.setvalues("Arathy", "arathy123@gmail.com", "9876543210", "abc villa, xyz street, ernakulam", "MG road","yshah","690522","");
	    ch.stateMthd();
	    ch.payMthd();
	
	}	

}
