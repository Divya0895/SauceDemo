package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;


public class LoginPage
{
	WebDriver driver;
	By usernameField = By.id("user-name");
	By passwordField = By.id("password");
	By loginButton = By.id("login-button");
	 By errorMessage = By.cssSelector("h3[data-test='error']");
	
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	public void login(String user,String pass)
	{
		driver.findElement(usernameField).sendKeys(user);
		driver.findElement(passwordField).sendKeys(pass);
		driver.findElement(loginButton).click();
	
	}
	public String getErrorMessage()
	{
		return driver.findElement(errorMessage).getText();
	}

}
