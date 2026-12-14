package pagepackage;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;
  
    @FindBy(xpath="/html/body/main/section/div/div[1]/div[1]/div/div/div/div[2]/div[1]/div[1]/div/div/button[2]")
    WebElement increase;
    @FindBy(xpath="/html/body/main/section/div/div[1]/div[1]/div/div/div/div[2]/div[1]/div[1]/div/div/button[1]")
    WebElement decrease;
    @FindBy(xpath="/html/body/main/section/div/div[1]/div[2]/div[2]/div/div[3]/button")
    WebElement checkOut;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
  

    public void increaseMthd() {
        wait.until(ExpectedConditions.elementToBeClickable(increase));
        increase.click();
    }
    public void decreaseMthd() {
        wait.until(ExpectedConditions.elementToBeClickable(decrease));
        decrease.click();
    }
    public void takeCartScreenshot() throws IOException
    {
        wait.until(ExpectedConditions.elementToBeClickable(checkOut));

        TakesScreenshot ts = (TakesScreenshot) driver;

        File src = ts.getScreenshotAs(OutputType.FILE);

        File dest = new File("./Screenshots/CartPage.png");

        FileUtils.copyFile(src, dest);
    }
    public void checkoutMthd() {
        checkOut.click();
    }
}