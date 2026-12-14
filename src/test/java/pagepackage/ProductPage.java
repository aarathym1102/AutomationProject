package pagepackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class ProductPage {
	WebDriver driver;
	
	
	@FindBy(xpath="/html/body/main/section/div/div[2]/div[2]/div[3]/button")
	WebElement addCart;
	@FindBy(xpath="/html/body/main/section/div/div[2]/div[2]/div[3]/button")
	WebElement goCart;
	@FindBy(xpath="/html/body/main/section/div/div[2]/h1")
	WebElement productName;

	@FindBy(xpath="/html/body/main/section/div/div[2]/div[1]/span")
	WebElement productPrice;

	public ProductPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
	}

	public String getProductName()
	{
	    return productName.getText();
	}

	public String getProductPrice()
	{
	    return productPrice.getText();
	}
	public void addCartMthd()
{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.elementToBeClickable(addCart));
		addCart.click();
		
	}
	public void goCartMthd()
	{
		goCart.click();
	}
	



	
	

}
