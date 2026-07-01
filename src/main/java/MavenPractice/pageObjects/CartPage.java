package MavenPractice.pageObjects;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import MavenPractice.AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents {
	
	WebDriver driver;
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	/*List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
	
	Assert.assertTrue(match);
	driver.findElement(By.cssSelector(".totalRow button")).click();*/

	
	@FindBy(css=".totalRow button")
	WebElement checkOutEle;
	
	@FindBy(css=".cartSection h3")
    List<WebElement> cartProducts;
	
	public Boolean verifyProductDisplay(String productName)
	{
		Boolean match = cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	public CheckoutPage goToCheckout()
	{
		waitForLoaderToDisappear();
		scrollToElement(checkOutEle);
		
		waitForElementToBeClickable(checkOutEle);
		//checkOutEle.click();
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", checkOutEle);
		return new CheckoutPage(driver);
	}
	

	
}
