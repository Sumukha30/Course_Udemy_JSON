package Ecomerce1.PageObjectmodel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Ecomerce1.AbstractComponent.AbstractComponent;

public class CartProduct extends AbstractComponent{
	WebDriver driver;
	public  CartProduct(WebDriver driver)
	{
		super (driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
//		List<WebElement> products= driver.findElements(By.cssSelector(".mb-3"));
	
	@FindBy(css=".cartSection h3")
	List<WebElement> cartProducts;
	
	@FindBy(css=".totalRow button")
	WebElement checkOut;
	
	public Boolean CheckProductsinCart(String ProductName)
	{
		Boolean match= cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(ProductName));
		Assert.assertTrue(match);
		return match;
	}
	public CheckOutPage CheckOut()
	{
		checkOut.click();
		CheckOutPage checkOutPage=new CheckOutPage(driver);
		return checkOutPage;
	}
	
}
