package role;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewUserManagement extends BasePage{

	public ViewUserManagement(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//p[normalize-space()='User Management']")private WebElement user_management;
	public void viewUserManagement() {
		user_management.click();
	}
}
