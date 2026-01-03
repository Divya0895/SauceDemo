package base;
import org.openqa.selenium.WebDriver;
import java.time.Duration;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

public class BaseTest
{
	public WebDriver driver;
	@BeforeMethod
	public void setup()
	{
		 driver=new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
		driver.get("https://www.saucedemo.com/");
	}
		
	@AfterMethod
	public void teardown()
	{
		if(driver!=null)
		{
			driver.quit();
		}
	}
}