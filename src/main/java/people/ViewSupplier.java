package people;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewSupplier extends BasePage{

	public ViewSupplier(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//p[normalize-space()='Supplier']")private WebElement view_supplier;
	public void viewSupplier() {
		view_supplier.click();
	}
}
