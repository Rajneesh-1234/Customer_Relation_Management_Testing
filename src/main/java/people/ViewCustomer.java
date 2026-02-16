package people;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewCustomer extends BasePage{

	public ViewCustomer(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//p[normalize-space()='Customer']")private WebElement view_customer;
	
	public void viewCustomer() {
		view_customer.click();
	}
	public boolean isViewCustomer() {
		  return driver.getCurrentUrl().contains("https://qpos.qtecsolution.com/admin/customers");
	}

}
