package Ecomerce1.PageObjectmodel;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import Ecomerce1.AbstractComponent.AbstractComponent;

public class CheckOutPage extends AbstractComponent{
	WebDriver driver;
	public  CheckOutPage(WebDriver driver)
	{
		super (driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css=".action__submit")
	WebElement submit;
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement Country;
	
	@FindBy(xpath="//button[contains(@class,'ta-item')][2]")
	WebElement selectCountry;
	
	By results=By.cssSelector(".ta-results");

	public void SelectCountry(String Countryname)
	{
		Actions a = new Actions(driver);
		a.sendKeys(Country,Countryname).build().perform();
		WaitForElementToAppear(results);
		selectCountry.click();
		
	}
	public ConfirmationPage SubmitOrder()
	{
		submit.click();
		ConfirmationPage confirmationPage=new ConfirmationPage(driver);
		return confirmationPage;
	}
	
}
