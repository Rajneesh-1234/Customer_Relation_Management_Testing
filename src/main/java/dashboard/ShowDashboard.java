package dashboard;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;
import base.DriverFactory;
import utils.WaitUtils;

public class ShowDashboard extends BasePage{

	public ShowDashboard(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//p[normalize-space()='Dashboard']")private WebElement dashboard;
	public void showDashboard() {
		WaitUtils.getWait(DriverFactory.getDriver());
		dashboard.click();
		WaitUtils.getWait(DriverFactory.getDriver());
	}

}
