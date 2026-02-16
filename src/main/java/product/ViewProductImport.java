package product;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewProductImport extends BasePage{

	public ViewProductImport(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//p[normalize-space()='Product Import']")private WebElement product_import;
	public void viewProductImport() {
		product_import.click();
	}
}
