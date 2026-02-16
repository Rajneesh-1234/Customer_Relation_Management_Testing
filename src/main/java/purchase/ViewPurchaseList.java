package purchase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewPurchaseList extends BasePage{

	public ViewPurchaseList(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//p[normalize-space()='Purchase List']")private WebElement view_purchaselist;
	public void viewPurchaseList() {
		view_purchaselist.click();
	}
}
