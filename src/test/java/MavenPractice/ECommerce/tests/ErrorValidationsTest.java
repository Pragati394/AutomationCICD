package MavenPractice.ECommerce.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import MavenPractice.TestComponents.BaseTest;
import MavenPractice.TestComponents.Retry;
import MavenPractice.pageObjects.CartPage;
import MavenPractice.pageObjects.LandingPage;
import MavenPractice.pageObjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {

	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException{
		
		String productName = "ADIDAS ORIGINAL";
		
		LandingPage landingPage = launchApplication();
		landingPage.loginApplication("anshika@gmail.com", "Hello12");
		//div[aria-label='Incorrect email or password.']
		Assert.assertEquals("Incorrect email password.",landingPage.getErrorMessage() );
		
	}
	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException{
		
		String productName = "ADIDAS ORIGINAL";
		
		LandingPage landingPage = launchApplication();
		ProductCatalogue productCatalogue= landingPage.loginApplication("dummy11@gmail.com", "Hello@12");
		
		List<WebElement> products = productCatalogue.getProductList();		
		productCatalogue.addToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		
		Boolean match = cartPage.verifyProductDisplay("ADIDAS ORIGINALL");
		
		Assert.assertFalse(match);
		
	}
}
