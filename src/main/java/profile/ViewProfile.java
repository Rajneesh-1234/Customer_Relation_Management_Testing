package profile;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;
import base.DriverFactory;
import utils.WaitUtils;

public class ViewProfile extends BasePage{

	public ViewProfile(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//a[@data-toggle='dropdown']")private WebElement dropdown;
	@FindBy(xpath = "//a[normalize-space()='Profile']")private WebElement profile;
	public void viewProfile() {
		dropdown.click();
		WaitUtils.getWait(DriverFactory.getDriver());
		profile.click();
	}
}
