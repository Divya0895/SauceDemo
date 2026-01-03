package tests;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import base.BaseTest;
public class LoginTest extends BaseTest {
    @Test
    public void testValidLogin() {
    	 LoginPage loginPage =new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }
    @Test
    public void testInvalidLogin() {
    	 LoginPage loginPage =new LoginPage(driver);
		loginPage.login("invalid_user", "invalid_password");
		
		Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface: Username and password do not match any user in this service"));
	}

    
	
}

