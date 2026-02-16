package people;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class AddSupplier extends BasePage{

	public AddSupplier(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//a[normalize-space()='Add New']")private WebElement add_supplier;
	public void addSupplierBtn() {
		add_supplier.click();
	}

}
