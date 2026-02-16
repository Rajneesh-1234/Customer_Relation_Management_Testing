package people;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class SearchCustomer extends BasePage{

	public SearchCustomer(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//input[@type='search']")private WebElement search_input;
	public void searchCustomer(String user) {
		search_input.sendKeys(user);
		search_input.sendKeys(Keys.ENTER);
	}

}
