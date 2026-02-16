package settings;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewWebsiteSettings extends BasePage{

	public ViewWebsiteSettings(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//p[normalize-space()='Website Settings']")private WebElement web_setting;
	public void viewWebsiteSettings() {
		web_setting.click();
	}
}
