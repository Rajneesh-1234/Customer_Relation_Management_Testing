package product;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewBrand extends BasePage{

	public ViewBrand(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//p[normalize-space()='Brand']")private WebElement view_brand;
	public void viewBrand() {
		view_brand.click();
	}
}
