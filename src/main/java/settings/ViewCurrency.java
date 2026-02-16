package settings;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewCurrency extends BasePage{

	public ViewCurrency(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//p[normalize-spa;ce()='Currency']")private WebElement view_currency;
	
	public void viewCurrency() {
		view_currency.click();
	}
}
