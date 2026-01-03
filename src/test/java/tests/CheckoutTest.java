package tests;
import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;
import org.testng.annotations.*;

public class CheckoutTest  extends BaseTest {
	@Test
	public void fillCheckoutInformationTest()
	{
		LoginPage loginPage =new LoginPage(driver);
		loginPage.login("standard_user","secret_sauce");
		
	   ProductPage	productPage=new ProductPage(driver);
		productPage.addProductToCart();
		productPage.goToCart();
		
	    CartPage	cartPage=new CartPage(driver);
		cartPage.proceedToCheckout();
		
		CheckoutPage checkoutPage=new CheckoutPage(driver);
		checkoutPage.fillCheckoutInformation("John","Doe","12345");
		// Add assertions here to verify navigation to the next checkout step
		assert driver.getCurrentUrl().contains("checkout-step-two.html");
	}

}
