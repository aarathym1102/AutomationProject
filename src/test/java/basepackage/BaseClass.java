package basepackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeMethod;


public class BaseClass {
 public static WebDriver driver;
 @BeforeMethod
 public void setUp()
 {
	 driver=new EdgeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://www.varmukil.in/");
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 }



}
