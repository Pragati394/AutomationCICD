package MavenPractice.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import MavenPractice.AbstractComponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents {

	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
/*driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("india");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		
		//driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]")).click();
		//GPT
		List<WebElement> countries = driver.findElements(By.cssSelector(".ta-item"));
		for(WebElement country : countries)
		{
			if(country.getText().contains("India"))
			{
				country.click();
				break;
			}
		}*/

	@FindBy(css="input[placeholder='Select Country']")
    WebElement country;
	
	@FindBy(css=".ta-results")
    WebElement results;
	
	@FindBy(css=".ta-item")
    List<WebElement> countryList;
	
	
	@FindBy(css=".action__submit")
    WebElement placeOrderBtn;
	
	
	
	public void selectCountry(String countryName)
	{
		country.sendKeys(countryName);
		waitForElementToAppear(By.cssSelector(".ta-results"));
		
		for(WebElement country : countryList)
		{
			if(country.getText().contains(countryName))
			{
				country.click();
				break;
			}
		}
	}
	public ConfirmationPage submitOrder()
	{
		scrollToElement(placeOrderBtn);
		waitForElementToBeClickable(placeOrderBtn);
		placeOrderBtn.click();
		return new ConfirmationPage(driver);
	}
	
	
	
	
	
	
	
	
	
}
