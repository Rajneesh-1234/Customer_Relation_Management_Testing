package sale;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewSale extends BasePage{

	public ViewSale(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//p[normalize-space()='Sale']")private WebElement view_sale;
	public void viewSale() {
		view_sale.click();
	}
	

}
