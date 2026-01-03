package tests;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;

public class CartTest extends BaseTest {
	@Test
	public void proceedToCheckoutTest()
	{
		LoginPage loginPage =new LoginPage(driver);
		loginPage.login("standard_user","secret_sauce");
		
	   ProductPage	productPage=new ProductPage(driver);
	   productPage.addProductToCart();
	   productPage.goToCart();
	
	   CartPage	cartPage=new CartPage(driver);
		cartPage.proceedToCheckout();
		// Add assertions here to verify navigation to checkout page
		assert driver.getCurrentUrl().contains("checkout-step-one.html");
	}
}