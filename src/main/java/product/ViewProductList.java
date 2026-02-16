package product;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewProductList extends BasePage{

	public ViewProductList(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//p[normalize-space()='Product List']")private WebElement view_productlist;
	public void viewProductList() {
		view_productlist.click();
	}

}
