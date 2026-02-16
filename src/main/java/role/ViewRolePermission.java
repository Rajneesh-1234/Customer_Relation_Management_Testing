package role;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewRolePermission extends BasePage{

	public ViewRolePermission(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//span[normalize-space()='Roles & Permissions']")private WebElement role_permission;
	public void viewRolePermission() {
		role_permission.click();
	}
}
