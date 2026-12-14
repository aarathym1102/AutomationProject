package testpackage;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepackage.BaseClass;
import pagepackage.HomePage;
import pagepackage.ProductPage;

public class ProdctTest extends BaseClass {
	@Test
	public void productTestMthd()
	{
		HomePage hp=new HomePage(driver);
		hp.searchMthd();
		hp.setValues("Reversible pearl and Multi");
		hp.product();
		
		
		ProductPage pp=new ProductPage(driver);
		String actualName = pp.getProductName();
		String actualPrice = pp.getProductPrice();

		Assert.assertEquals(actualName, "Reversible pearl and Multi");

		Assert.assertEquals(actualPrice, "₹649.00");

		System.out.println("Product name verified");
		System.out.println("Product price verified");
       pp.addCartMthd();
       pp.goCartMthd();
		
		
	}

}
