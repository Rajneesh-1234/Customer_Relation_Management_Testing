package product;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewProduct extends BasePage{

	public ViewProduct(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//p[normalize-space()='Product']")private WebElement view_product;
	public void viewProduct() {
		view_product.click();
	}

}
