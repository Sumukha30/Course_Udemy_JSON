package Ecomerce.StepDefinations;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Ecomerce.TestComponents.Basetest;
import Ecomerce1.PageObjectmodel.CartProduct;
import Ecomerce1.PageObjectmodel.CheckOutPage;
import Ecomerce1.PageObjectmodel.ConfirmationPage;
import Ecomerce1.PageObjectmodel.LandingPage;
import Ecomerce1.PageObjectmodel.ProductCatalog;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinationsImpl extends Basetest {
	
	public LandingPage landingPage;
	public ProductCatalog productCatalog;
	public CartProduct cartProduct;
	public ConfirmationPage confirmationPage;
	
	@Given("I landed on Ecomerce Page")
	public void I_landed_on_Ecomerce_Page() throws IOException
	{
		landingPage=launchApplication();
	}
	@Given ("^Logged with username (.+) and password (.+)$")
	public void logged_with_username_and_password(String username, String password)
	{
		productCatalog=landingPage.LoginApplication(username,password);
	}
	@When ("^i add product (.+) to cart$")
	public void i_add_product_to_cart(String ProductName)
	{
		List<WebElement> products= productCatalog.getProductList();
		productCatalog.addProductToCart(ProductName);
	}
    @When ("^checkout (.+) and Submit the Order$")
    public void checkout_and_submit_the_order(String ProductName)
    {
		cartProduct=productCatalog.goToCartPage();
		
		Boolean match= cartProduct.CheckProductsinCart(ProductName);
		Assert.assertTrue(match);
		CheckOutPage checkOutPage=cartProduct.CheckOut();
		
		checkOutPage.SelectCountry("India");
		confirmationPage=checkOutPage.SubmitOrder();
    }
    @Then ("{string} Message is displayed on confirmation page.")
    public void Message_displayed_on_Confirmation_page(String string)
    {
    	String confirmMessage= confirmationPage.getConfirmationMessage();		
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		driver.close();
    }
    @Then ("{string} Message is displayed.")
    public void Something_Message_displayed(String strArg1)
    {
    	Assert.assertEquals(strArg1, landingPage.getErrorMessage());
    	driver.close();
    }
}
