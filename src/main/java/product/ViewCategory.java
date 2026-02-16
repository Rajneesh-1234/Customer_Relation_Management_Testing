package product;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewCategory extends BasePage{

	public ViewCategory(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//p[normalize-space()='Category']")private WebElement view_category;
	public void viewCategory() {
		view_category.click();
	}

}
