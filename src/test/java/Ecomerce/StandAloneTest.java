package Ecomerce;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Ecomerce.TestComponents.Basetest;
import Ecomerce1.PageObjectmodel.CartProduct;
import Ecomerce1.PageObjectmodel.CheckOutPage;
import Ecomerce1.PageObjectmodel.ConfirmationPage;
import Ecomerce1.PageObjectmodel.LandingPage;
import Ecomerce1.PageObjectmodel.OrderPage;
import Ecomerce1.PageObjectmodel.ProductCatalog;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.github.bonigarcia.wdm.WebDriverManager;


public class StandAloneTest extends Basetest {
	//String ProductName="ZARA COAT 3";
	@Test(dataProvider="getData",groups="PurchaseOrder")
	public void StandAloneTest(HashMap <String,String> input ) throws IOException
	{
		
		
		ProductCatalog productCatalog=landingPage.LoginApplication(input.get("email"),input.get("password"));
		
		List<WebElement> products= productCatalog.getProductList();
		// Add product to cart
		productCatalog.addProductToCart(input.get("ProductName"));
		CartProduct cartProduct=productCatalog.goToCartPage();
		
		Boolean match= cartProduct.CheckProductsinCart(input.get("ProductName"));
		Assert.assertTrue(match);
		CheckOutPage checkOutPage=cartProduct.CheckOut();
		
		checkOutPage.SelectCountry("India");
		ConfirmationPage confirmationPage=checkOutPage.SubmitOrder();

		String confirmMessage= confirmationPage.getConfirmationMessage();
		
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));

	}
	
	@Test (dependsOnMethods= {"StandAloneTest"})
	public void OrderHistoryTest()
	{
		String ProductName="ZARA COAT 3";
		ProductCatalog productCatalog=landingPage.LoginApplication("ksy@gmail.com","Test@123");
		OrderPage orderPage=productCatalog.goToOrderPage();
		Assert.assertTrue(orderPage.VerifyOrderDisplay(ProductName));
	}
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		List<HashMap<String,String>> data= getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//Ecomerce//data//PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
	
	/*	@DataProvider
	public Object[][] getData()
	{
		HashMap <String,String> map= new HashMap <String,String>();
		map.put("email","ksy@gmail.com");
		map.put("password", "Test@123");
		map.put("ProductName", "ZARA COAT 3");
		
		HashMap <String,String> map1= new HashMap <String,String>();
		map1.put("email","ksy1@gmail.com");
		map1.put("password", "Test@123");
		map1.put("ProductName", "ADIDAS ORIGINAL");
		
		return new Object[][] {{map},{map1}};
	}*/
/*	@DataProvider
	public Object[][] getData()
	{
	
		return new Object[][] {{"ksy@gmail.com","Test@123","ZARA COAT 3"},{"ksy1@gmail.com","Test@123","ADIDAS ORIGINAL"}};
	}*/
}

