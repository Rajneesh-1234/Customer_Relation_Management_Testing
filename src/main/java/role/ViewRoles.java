package role;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewRoles extends BasePage{

	public ViewRoles(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//p[normalize-space()='Roles']")private WebElement roles;
	public void viewRoles() {
		roles.click();
	}

}
