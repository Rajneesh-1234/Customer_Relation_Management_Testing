package settings;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewGeneralSetting extends BasePage{

	public ViewGeneralSetting(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//p[normalize-space()='General Settings']")private WebElement general_setting;
	public void viewGeneralSettings() {
		general_setting.click();
	}
}
