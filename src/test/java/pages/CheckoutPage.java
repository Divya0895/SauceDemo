package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
	WebDriver driver;
	By firstNameField = By.id("first-name");
	By lastNameField = By.id("last-name");
	By postalCodeField = By.id("postal-code");
	By continueButton = By.id("continue");
	
	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
	}
	public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
		driver.findElement(firstNameField).sendKeys(firstName);
		driver.findElement(lastNameField).sendKeys(lastName);
		driver.findElement(postalCodeField).sendKeys(postalCode);
		driver.findElement(continueButton).click();
	}
}

