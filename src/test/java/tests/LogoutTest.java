package tests;
import pages.LoginPage;
import pages.LogoutPage;
import org.testng.annotations.*;

import base.BaseTest;
public class LogoutTest  extends BaseTest {
	 @Test
	 public void logoutTest()
	 {
		 // The actual logout is performed in theloginPage=new LoginPage(driver);
			LoginPage loginPage =new LoginPage(driver);
			loginPage.login("standard_user","secret_sauce");
			
		    LogoutPage	logoutPage=new LogoutPage(driver);
			logoutPage.logout();
			// Add assertions here to verify successful logout
			assert driver.getCurrentUrl().equals("https://www.saucedemo.com/");
	 }
	 
	
	
}