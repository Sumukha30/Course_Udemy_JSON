package Ecomerce;


import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import Ecomerce.TestComponents.Basetest;
import Ecomerce1.PageObjectmodel.CartProduct;
import Ecomerce1.PageObjectmodel.ProductCatalog;

import Ecomerce.TestComponents.*;
public class ErrorValidation extends Basetest {
	@Test (groups={"ErrorHandling"},retryAnalyzer=Ecomerce.TestComponents.Retry.class)
	public void LoginErrorValidation()
	{
		String ProductName="ZARA COAT 3";
		
		landingPage.LoginApplication("ksy@gmail.com","Test@12345");
		String Errormsg=landingPage.getErrorMessage(); 
		Assert.assertEquals("Incorrect email password.", Errormsg);

	}
	@Test
	public void ProductErrorValidation() throws IOException
	{
		String ProductName="ZARA COAT 3";
		
		ProductCatalog productCatalog=landingPage.LoginApplication("ksy1@gmail.com","Test@123");
		
		List<WebElement> products= productCatalog.getProductList();
		// Add product to cart
		productCatalog.addProductToCart(ProductName);
		CartProduct cartProduct=productCatalog.goToCartPage();
		System.out.println(cartProduct);
		Boolean match= cartProduct.CheckProductsinCart("ZARA COAT 33");
		Assert.assertFalse(match);


	}
}
