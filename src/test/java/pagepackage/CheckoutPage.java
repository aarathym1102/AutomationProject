package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;


public class CheckoutPage {
WebDriver driver;
@FindBy(xpath="/html/body/main/section/div/div[1]/div/div[2]/form/div[1]/input")
WebElement nameField;

@FindBy(xpath="/html/body/main/section/div/div[1]/div/div[2]/form/div[2]/input")
WebElement emailField;
@FindBy(xpath="/html/body/main/section/div/div[1]/div/div[2]/form/div[3]/div/div[2]/input")
WebElement phoneNum;
@FindBy(xpath="/html/body/main/section/div/div[1]/div/div[2]/form/div[4]/input")
WebElement adress;
@FindBy(xpath="/html/body/main/section/div/div[1]/div/div[2]/form/div[5]/div[1]/input")
WebElement streetField;
@FindBy(xpath="/html/body/main/section/div/div[1]/div/div[2]/form/div[5]/div[2]/input")
WebElement areaField;
@FindBy(xpath="//*[@id=\"country_obj\"]")
WebElement country;
@FindBy(xpath="/html/body/main/section/div/div[1]/div/div[2]/form/div[6]/div[2]/select")
WebElement state;
@FindBy(xpath="/html/body/main/section/div/div[1]/div/div[2]/form/div[7]/div[1]/div/input")
WebElement pin;
@FindBy(xpath="/html/body/main/section/div/div[1]/div/div[2]/form/div[7]/div[2]/input")
WebElement city;
@FindBy(xpath="/html/body/main/section/div/div[2]/div/div/button")
WebElement payment;
@FindBy(xpath="/html/body/main/section/div/div[2]/div/div/button/div")
WebElement makePay;



public CheckoutPage(WebDriver driver)
{
	this.driver=driver;
			PageFactory.initElements(driver, this);
}
public void setvalues(String Nme, String Emaiil,String phNum,String adrss,String street,String area,String pinn,String cityyy )
{
   nameField.sendKeys(Nme);
   emailField.sendKeys(Emaiil);
   phoneNum.sendKeys(phNum);
   adress.sendKeys(adrss);
   streetField.sendKeys(street);
   areaField.sendKeys(area);
   pin.sendKeys(pinn);
   city.sendKeys(cityyy);
 
}

public void countryMthd()
{
	country.click();
}
public void stateMthd()
{
	Select s=new Select(state);
	s.selectByVisibleText("Kerala");
}
public void payMthd()
{
	makePay.click();
}
}
