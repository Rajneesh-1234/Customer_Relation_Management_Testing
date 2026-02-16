package role;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewPermission extends BasePage{

	public ViewPermission(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//p[normalize-space()='Permissions']")private WebElement permission;
	public void viewPermission() {
		permission.click();
	}

}
