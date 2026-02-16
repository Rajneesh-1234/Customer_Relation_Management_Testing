package product;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewUnit extends BasePage{

	public ViewUnit(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//p[normalize-space()='Unit']")private WebElement view_unit;
	
	public void viewUnit() {
		view_unit.click();
	}

}
