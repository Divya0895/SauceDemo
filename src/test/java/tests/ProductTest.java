package tests;
import pages.LoginPage;
import pages.ProductPage;
import org.testng.annotations.*;

import base.BaseTest;

import org.testng.Assert;
public class ProductTest extends BaseTest {
	
		@Test
		public void addToCartTest()
		{
			LoginPage loginPage=new LoginPage(driver);
			loginPage.login("standard_user","secret_sauce");
			
			ProductPage productPage=new ProductPage(driver);
			productPage.addProductToCart();
			productPage.goToCart();
			// Add assertions here to verify the product is in the cart
			Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"));
		}			
}