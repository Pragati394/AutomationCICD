package MavenPractice.AbstractComponents;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import MavenPractice.pageObjects.CartPage;
import MavenPractice.pageObjects.OrderPage;

public class AbstractComponents{

	WebDriver driver;
	
	public AbstractComponents(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="[routerlink*='cart']")
	WebElement cartHeader;
	
	@FindBy(css="[routerlink*='myorders']")
	WebElement orderHeader;

	public void waitForElementToAppear(WebElement ele2)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(ele2));
	}
	
	public void waitForElementToAppear(By findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void waitForLoaderToDisappear()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
	}
	
	
	public CartPage goToCartPage()
	{
	waitForLoaderToDisappear();
	scrollToElement(cartHeader);
	//waitForElementToAppear(cartHeader);
	waitForElementToBeClickable(cartHeader);
	//cartHeader.click();
	((JavascriptExecutor)driver).executeScript("arguments[0].click();", cartHeader);
	CartPage cartPage = new CartPage(driver);
	return cartPage;
	}
	
	public OrderPage goToOrdersPage()
	{
	
	scrollToElement(orderHeader);
	waitForElementToAppear(orderHeader);
	waitForElementToBeClickable(orderHeader);
	orderHeader.click();
	OrderPage orderPage = new OrderPage(driver);
	return orderPage;
	}
	
	public void waitForElementToDisappear(WebElement ele) throws InterruptedException
	{
		//Thread.sleep(1000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOf(ele));
		
	}
	public void scrollToElement(WebElement element)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
	}
	public void waitForElementToBeClickable(WebElement ele1)
	{
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(ele1));
		
	}
	
}
