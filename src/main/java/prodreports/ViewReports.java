package prodreports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewReports extends BasePage{

	public ViewReports(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//p[normalize-space()='Reports']")private WebElement view_report;
	
	public void viewReports() {
		view_report.click();
	}

}
