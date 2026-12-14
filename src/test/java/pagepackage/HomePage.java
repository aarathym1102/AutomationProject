package pagepackage;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	@FindBy(xpath="/html/body/header/div/div/nav/div[1]/input")
	WebElement searchArea;
	@FindBy(xpath="/html/body/header/div/div/nav/div[1]/div/div/div[1]/img")
	WebElement prdctSuggstn;
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	public void searchMthd()
	{
		searchArea.click();
	}

	public void setValues(String name)
	{
	searchArea.sendKeys(name);
	}
	public void product() {
		prdctSuggstn.click();
	}
	
}
