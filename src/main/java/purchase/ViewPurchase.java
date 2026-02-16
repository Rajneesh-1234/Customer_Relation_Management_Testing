package purchase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class ViewPurchase extends BasePage{

	public ViewPurchase(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//p[normalize-space()='Purchase']")private WebElement view_purchase;
	public void viewPurchase() {
		view_purchase.click();
	}

}
