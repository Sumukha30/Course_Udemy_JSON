package Ecomerce1.PageObjectmodel;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Ecomerce1.AbstractComponent.AbstractComponent;

public class LandingPage  extends AbstractComponent {
	WebDriver driver;
	public  LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement userPassword;
	
	@FindBy(id="login")
	WebElement login;
	
	
	@FindBy(css = "div[aria-label*='Incorrect email']")
	WebElement errorMessage;
	
	public ProductCatalog LoginApplication(String email,String password)
	{
		userEmail.sendKeys(email);
		userPassword.sendKeys(password);
		login.click();
		ProductCatalog productCatalog=new ProductCatalog(driver);
		return productCatalog;
	}
	public String getErrorMessage()
	{
		WaitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");
	}
}
