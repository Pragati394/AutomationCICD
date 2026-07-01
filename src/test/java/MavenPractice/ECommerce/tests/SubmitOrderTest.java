package MavenPractice.ECommerce.tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import MavenPractice.TestComponents.BaseTest;
import MavenPractice.pageObjects.CartPage;
import MavenPractice.pageObjects.CheckoutPage;
import MavenPractice.pageObjects.ConfirmationPage;
import MavenPractice.pageObjects.LandingPage;
import MavenPractice.pageObjects.OrderPage;
import MavenPractice.pageObjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {

	String productName = "ADIDAS ORIGINAL";
	@Test(dataProvider="getData", groups = {"Purchase"})
	public void submitOrder(HashMap<String,String>input) throws IOException, InterruptedException{
		
		LandingPage landingPage = launchApplication();
		ProductCatalogue productCatalogue= landingPage.loginApplication(input.get("email"),(input.get("password")));
		
		List<WebElement> products = productCatalogue.getProductList();		
		productCatalogue.addToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();
		
		Boolean match = cartPage.verifyProductDisplay(input.get("product"));
		
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("India");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		
		String confirmMessage= confirmationPage.getConfirmationMessage();
		
		AssertJUnit.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistory()
	{
		ProductCatalogue productCatalogue= landingPage.loginApplication("dummy11@gmail.com", "Hello@12");
		OrderPage orderPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
	}
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{

		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//MavenPractice//Data//PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
	
}
//HashMap<String,String> map = new HashMap<String,String>();
//map.put("email", "dummy11@gmail.com");
//map.put("password", "Hello@12");
//map.put("product", "ADIDAS ORIGINAL");
//
//HashMap<String,String> map1 = new HashMap<String,String>();
//map1.put("email", "anshika@gmail.com");
//map1.put("password", "Iamking@000");
//map1.put("product","ZARA COAT 3");

