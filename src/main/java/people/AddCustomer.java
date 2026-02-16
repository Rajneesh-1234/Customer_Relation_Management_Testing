package people;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class AddCustomer extends BasePage{

	public AddCustomer(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//a[normalize-space()='Add New']")private WebElement create_customer;
	public void createCustomerBtn() {
		create_customer.click();
	}

}
