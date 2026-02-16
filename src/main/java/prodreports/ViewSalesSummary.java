package prodreports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewSalesSummary extends BasePage {

	public ViewSalesSummary(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//p[normalize-space()='Sales Summary']")
	private WebElement view_salessummary;

	public void viewSalesSummary() {
		view_salessummary.click();
	}

}
