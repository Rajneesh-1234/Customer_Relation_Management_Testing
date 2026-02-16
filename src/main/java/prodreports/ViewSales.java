package prodreports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewSales extends BasePage{

	public ViewSales(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//p[normalize-space()='Sales']")private WebElement view_sales;
	public void viewSales() {
		view_sales.click();
	}

}
